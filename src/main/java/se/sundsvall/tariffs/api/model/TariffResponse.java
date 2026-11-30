package se.sundsvall.tariffs.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "Single grid tariff object.")
public record TariffResponse(

	@Schema(requiredMode = REQUIRED) Tariff tariff,

	@Schema(requiredMode = REQUIRED) List<CalendarPattern> calendarPatterns) {
}
