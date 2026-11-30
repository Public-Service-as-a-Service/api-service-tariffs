package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "A time period in which fixed price details are defined.")
public record FixedPriceComponent(

	@Schema(requiredMode = REQUIRED, format = "uuid", example = "216783ff-5dda-4c38-b491-d6f0fcee9a9b") String id,

	@Schema(requiredMode = REQUIRED, example = "Fast avgift 2026") String name,

	String description,

	@Schema(requiredMode = REQUIRED, description = "Publicly available price or customer specific (public|specific).", example = "public") String type,

	@Schema(requiredMode = REQUIRED, description = "Reference to be used to identify this price component in the cost function.", example = "main") String reference,

	@Schema(requiredMode = REQUIRED) DateInterval validPeriod,

	@Schema(requiredMode = REQUIRED) Price price,

	@Schema(requiredMode = REQUIRED, format = "duration", example = "P1Y") String pricedPeriod) {
}
