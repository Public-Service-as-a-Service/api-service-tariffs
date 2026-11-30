package se.sundsvall.tariffs.api.model;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@Schema(description = "Search parameters.")
public record TariffsSearchRequest(

	@ArraySchema(schema = @Schema(description = "Identifier for a physical metering point (MPID)", example = "735999109000000006")) @Schema(requiredMode = REQUIRED) List<String> meteringPointIds) {
}
