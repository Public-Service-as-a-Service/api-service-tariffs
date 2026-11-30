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
import org.springframework.web.bind.annotation.RestController;
import se.sundsvall.dept44.common.validators.annotation.ValidMunicipalityId;
import se.sundsvall.tariffs.api.model.InfoResponse;
import se.sundsvall.tariffs.api.model.ProblemDetails;
import se.sundsvall.tariffs.service.TariffService;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static se.sundsvall.tariffs.api.ResponseUtil.cached;

@RestController
@Validated
@RequestMapping("/{municipalityId}/info")
@Tag(name = "Information", description = "Information about the API implementation")
class InfoResource {

	private final TariffService tariffService;

	InfoResource(final TariffService tariffService) {
		this.tariffService = tariffService;
	}

	@GetMapping(produces = APPLICATION_JSON_VALUE)
	@Operation(operationId = "GetInfo", summary = "Get information about the API implementation.", responses = {
		@ApiResponse(responseCode = "200", description = "Information about the API implementation.", useReturnTypeSchema = true),
		@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = ProblemDetails.class)))
	})
	ResponseEntity<InfoResponse> getInfo(
		@Parameter(name = "municipalityId", description = "Municipality id", example = "2281") @PathVariable @ValidMunicipalityId final String municipalityId) {
		return cached(tariffService.getInfo());
	}
}
