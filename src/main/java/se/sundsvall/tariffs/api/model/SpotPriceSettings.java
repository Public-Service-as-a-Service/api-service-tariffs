package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "Settings for a spot price relative pricing component.")
public record SpotPriceSettings(

	@Schema(requiredMode = REQUIRED, description = "A number used to multiply the electricity markets spot price to get a price for this price component.", example = "1.25") BigDecimal multiplier,

	@Schema(requiredMode = REQUIRED, description = "The currency for all related prices.", example = "SEK") String currency) {
}
