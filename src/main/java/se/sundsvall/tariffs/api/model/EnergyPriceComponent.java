package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "A time period in which energy price details are defined.")
public record EnergyPriceComponent(

	@Schema(requiredMode = REQUIRED, format = "uuid", example = "216783ff-5dda-4c38-b491-d6f0fcee9a9b") String id,

	@Schema(requiredMode = REQUIRED, example = "Elöverföring") String name,

	String description,

	@Schema(requiredMode = REQUIRED, description = "fixed|spot", example = "fixed") String type,

	@Schema(requiredMode = REQUIRED, description = "Reference to be used to identify this price component in the cost function.", example = "main") String reference,

	@Schema(requiredMode = REQUIRED) DateInterval validPeriod,

	Price price,

	@Schema(requiredMode = REQUIRED, description = "Unit of energy measurement for the price rate.", example = "kWh") String unit,

	SpotPriceSettings spotPriceSettings,

	List<RecurringPeriod> recurringPeriods) {
}
