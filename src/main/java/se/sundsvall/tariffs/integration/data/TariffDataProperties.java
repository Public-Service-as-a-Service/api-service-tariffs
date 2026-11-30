package se.sundsvall.tariffs.integration.data;

import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.io.Resource;
import org.springframework.validation.annotation.Validated;

/**
 * Locations of the static data files published by the service. Any Spring resource location is supported, e.g.
 * "classpath:data/tariffs.json" (default, files checked in to the repository) or "file:/path/to/tariffs.json".
 *
 * @param infoLocation    location of the file served on /info
 * @param tariffsLocation location of the file served on /tariffs
 */
@Validated
@ConfigurationProperties(prefix = "tariff-data")
public record TariffDataProperties(@NotNull Resource infoLocation, @NotNull Resource tariffsLocation) {
}
