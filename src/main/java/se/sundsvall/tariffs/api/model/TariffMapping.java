package se.sundsvall.tariffs.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "Mapping between a tariff and metering point ids.")
public record TariffMapping(

	@Schema(requiredMode = REQUIRED, format = "uuid") String tariffId,

	@Schema(requiredMode = REQUIRED) List<String> meteringPointIds) {
}
