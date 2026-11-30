package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "Price, VAT and currency.")
public record Price(

	@Schema(requiredMode = REQUIRED, format = "decimal", example = "171.32") BigDecimal priceExVat,

	@Schema(format = "decimal", example = "214.15") BigDecimal priceIncVat,

	@Schema(requiredMode = REQUIRED, description = "The currency for all related prices.", example = "SEK") String currency) {
}
