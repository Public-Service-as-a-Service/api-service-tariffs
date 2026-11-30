package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "A time period in which power price details are defined.")
public record PowerPriceComponent(

	@Schema(requiredMode = REQUIRED, format = "uuid", example = "216783ff-5dda-4c38-b491-d6f0fcee9a9b") String id,

	@Schema(requiredMode = REQUIRED, example = "Aktiv effekt 2026") String name,

	String description,

	@Schema(requiredMode = REQUIRED, description = "peak|dynamic", example = "peak") String type,

	@Schema(requiredMode = REQUIRED, description = "Reference to be used to identify this price component in the cost function.", example = "main") String reference,

	@Schema(requiredMode = REQUIRED) DateInterval validPeriod,

	Price price,

	@Schema(description = "Unit for the power price rate.", example = "kW") String unit,

	@Schema(description = "Root relative or absolute path to the prices endpoint.", example = "/prices?product=HOUR_63A_HOUSE") String url,

	PeakIdentificationSettings peakIdentificationSettings,

	List<RecurringPeriod> recurringPeriods) {
}
