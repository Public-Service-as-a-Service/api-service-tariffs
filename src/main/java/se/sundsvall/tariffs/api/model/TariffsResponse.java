package se.sundsvall.tariffs.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "All publicly available tariffs without any customer data.")
public record TariffsResponse(

	@Schema(requiredMode = REQUIRED) List<Tariff> tariffs,

	@Schema(requiredMode = REQUIRED) List<CalendarPattern> calendarPatterns) {
}
