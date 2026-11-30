package se.sundsvall.tariffs.integration.data;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import se.sundsvall.tariffs.api.model.InfoResponse;
import se.sundsvall.tariffs.api.model.Tariff;
import se.sundsvall.tariffs.api.model.TariffsResponse;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.ObjectMapper;

import static java.util.Objects.requireNonNull;

/**
 * Reads the static tariff data files once, at startup. Invalid or unreadable files make the application fail to start,
 * so that a broken data file is never published.
 */
@Component
public class TariffDataRepository {

	private static final Logger LOGGER = LoggerFactory.getLogger(TariffDataRepository.class);

	private final InfoResponse info;
	private final TariffsResponse tariffs;

	public TariffDataRepository(final TariffDataProperties properties, final ObjectMapper objectMapper) {
		this.info = read(properties.infoLocation(), InfoResponse.class, objectMapper);
		this.tariffs = read(properties.tariffsLocation(), TariffsResponse.class, objectMapper);
		validate(tariffs);
		LOGGER.info("Loaded {} tariffs and {} calendar patterns from {}", tariffs.tariffs().size(), tariffs.calendarPatterns().size(), properties.tariffsLocation().getDescription());
	}

	public InfoResponse getInfo() {
		return info;
	}

	public TariffsResponse getTariffs() {
		return tariffs;
	}

	public Optional<Tariff> findTariffById(final String id) {
		return tariffs.tariffs().stream()
			.filter(tariff -> tariff.id().equalsIgnoreCase(id))
			.findFirst();
	}

	private static <T> T read(final Resource resource, final Class<T> type, final ObjectMapper objectMapper) {
		try (final var inputStream = resource.getInputStream()) {
			return requireNonNull(objectMapper.readerFor(type)
				.with(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
				.readValue(inputStream), "Empty data file");
		} catch (final IOException | RuntimeException e) {
			throw new IllegalStateException("Unable to read tariff data from %s".formatted(resource.getDescription()), e);
		}
	}

	private static void validate(final TariffsResponse tariffs) {
		if (tariffs.tariffs() == null || tariffs.calendarPatterns() == null) {
			throw new IllegalStateException("Tariff data must contain both 'tariffs' and 'calendarPatterns'");
		}
		final var ids = new HashSet<String>();
		tariffs.tariffs().stream()
			.map(Tariff::id)
			.forEach(id -> {
				if (id == null || !ids.add(id.toLowerCase())) {
					throw new IllegalStateException("Tariff data contains a missing or duplicated tariff id: %s".formatted(id));
				}
			});
		final var patternReferences = tariffs.calendarPatterns().stream().map(p -> p.reference()).toList();
		if (patternReferences.size() != new HashSet<>(patternReferences).size()) {
			throw new IllegalStateException("Tariff data contains duplicated calendar pattern references: %s".formatted(List.copyOf(patternReferences)));
		}
	}
}
