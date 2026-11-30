package se.sundsvall.tariffs.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import se.sundsvall.dept44.common.validators.annotation.ValidMunicipalityId;
import se.sundsvall.tariffs.api.model.ProblemDetails;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static se.sundsvall.tariffs.api.exception.TariffApiException.notImplemented;

@RestController
@Validated
@RequestMapping("/{municipalityId}/prices")
@Tag(name = "Price", description = "Price operations")
class PriceResource {

	@GetMapping(produces = APPLICATION_JSON_VALUE)
	@Operation(operationId = "GetPrices", summary = "Get prices for a price component.", description = "Not implemented by this server, always responds with 501 Not Implemented.", responses = {
		@ApiResponse(responseCode = "501", description = "Not Implemented", content = @Content(mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = ProblemDetails.class)))
	})
	ResponseEntity<Void> getPrices(
		@Parameter(name = "municipalityId", description = "Municipality id", example = "2281") @PathVariable @ValidMunicipalityId final String municipalityId,
		@Parameter(description = "A price component id.") @RequestParam(required = false) final String componentId,
		@Parameter(description = "The product defined in the parent tariff object of the power price component.") @RequestParam(required = false) final String product,
		@Parameter(description = "Get all defined prices for the given date.") @RequestParam(required = false) final String date,
		@Parameter(description = "Get all defined prices from this time and forward.") @RequestParam(required = false) final String fromIncluding,
		@Parameter(description = "Get all defined prices up to this time.") @RequestParam(required = false) final String toExcluding) {
		throw notImplemented();
	}
}
