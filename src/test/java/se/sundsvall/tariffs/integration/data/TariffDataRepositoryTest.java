package se.sundsvall.tariffs.integration.data;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TariffDataRepositoryTest {

	private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

	private static TariffDataRepository create(final String info, final String tariffs) {
		return new TariffDataRepository(new TariffDataProperties(new ClassPathResource(info), new ClassPathResource(tariffs)), JSON_MAPPER);
	}

	@Test
	void loadsCheckedInDataFiles() {
		final var repository = create("data/info.json", "data/tariffs.json");

		assertThat(repository.getInfo().apiVersion()).isEqualTo("0.4.0");
		assertThat(repository.getInfo().operator()).isEqualTo("Sundsvall Elnät AB");
		assertThat(repository.getTariffs().tariffs()).hasSize(11);
		assertThat(repository.getTariffs().calendarPatterns()).hasSize(1);

		final var tariff = repository.findTariffById("A8855FE8-775D-5041-BEAE-5AEB0DDFDD34");
		assertThat(tariff).hasValueSatisfying(t -> {
			assertThat(t.name()).isEqualTo("Säkringsabonnemang 16 A");
			assertThat(t.fixedPrice().components().getFirst().price().priceIncVat()).isEqualByComparingTo(new BigDecimal("5188.75"));
		});
		assertThat(repository.findTariffById("00000000-0000-0000-0000-000000000000")).isEmpty();
	}

	@Test
	void failsOnDuplicatedTariffIds() {
		assertThatThrownBy(() -> create("data/info.json", "testdata/tariffs-duplicated-id.json"))
			.isInstanceOf(IllegalStateException.class)
			.hasMessage("Tariff data contains a missing or duplicated tariff id: 2bb5fe57-44f9-5421-8d18-52ddf0703be1");
	}

	@Test
	void failsOnUnknownProperty() {
		assertThatThrownBy(() -> create("data/info.json", "testdata/tariffs-unknown-property.json"))
			.isInstanceOf(IllegalStateException.class)
			.hasMessageStartingWith("Unable to read tariff data from class path resource [testdata/tariffs-unknown-property.json]");
	}

	@Test
	void failsOnMissingFile() {
		assertThatThrownBy(() -> create("data/info.json", "testdata/does-not-exist.json"))
			.isInstanceOf(IllegalStateException.class)
			.hasMessageStartingWith("Unable to read tariff data from class path resource [testdata/does-not-exist.json]");
	}

	@Test
	void failsOnMissingCalendarPatterns() {
		assertThatThrownBy(() -> create("data/info.json", "testdata/tariffs-missing-calendar-patterns.json"))
			.isInstanceOf(IllegalStateException.class)
			.hasMessage("Tariff data must contain both 'tariffs' and 'calendarPatterns'");
	}
}
