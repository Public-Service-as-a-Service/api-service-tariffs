package se.sundsvall.tariffs.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "Tariffs matching the search criteria and mapping between tariff and search parameters.")
public record TariffsSearchResponse(

	@Schema(requiredMode = REQUIRED) List<Tariff> tariffs,

	@Schema(requiredMode = REQUIRED) List<TariffMapping> mappings) {
}
