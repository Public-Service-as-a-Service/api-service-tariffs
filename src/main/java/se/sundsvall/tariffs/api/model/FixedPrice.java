package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "Prices and information for the fixed price component of the tariff.")
public record FixedPrice(

	@Schema(requiredMode = REQUIRED, format = "uuid", example = "216783ff-5dda-4c38-b491-d6f0fcee9a9b") String id,

	@Schema(requiredMode = REQUIRED, description = "A short human readable name.") String name,

	@Schema(description = "A longer explanatory text.") String description,

	@Schema(requiredMode = REQUIRED, description = "A pseudo code function that describes how to calculate the cost for a set of price components.", example = "sum(price(c))") String costFunction,

	@ArraySchema(schema = @Schema(implementation = FixedPriceComponent.class)) @Schema(requiredMode = REQUIRED) List<FixedPriceComponent> components) {
}
