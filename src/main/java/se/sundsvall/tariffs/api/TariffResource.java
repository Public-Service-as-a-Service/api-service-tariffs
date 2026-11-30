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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.sundsvall.dept44.common.validators.annotation.ValidMunicipalityId;
import se.sundsvall.dept44.common.validators.annotation.ValidUuid;
import se.sundsvall.tariffs.api.model.ProblemDetails;
import se.sundsvall.tariffs.api.model.TariffResponse;
import se.sundsvall.tariffs.api.model.TariffsResponse;
import se.sundsvall.tariffs.api.model.TariffsSearchRequest;
import se.sundsvall.tariffs.api.model.TariffsSearchResponse;
import se.sundsvall.tariffs.service.TariffService;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static se.sundsvall.tariffs.api.ResponseUtil.cached;
import static se.sundsvall.tariffs.api.exception.TariffApiException.notImplemented;

@RestController
@Validated
@RequestMapping("/{municipalityId}/tariffs")
@Tag(name = "Tariff", description = "Grid tariff operations")
class TariffResource {

	private final TariffService tariffService;

	TariffResource(final TariffService tariffService) {
		this.tariffService = tariffService;
	}

	@GetMapping(produces = APPLICATION_JSON_VALUE)
	@Operation(operationId = "GetTariffs", summary = "Get a collection of publicly available tariffs for the DSO without any customer data.", responses = {
		@ApiResponse(responseCode = "200", description = "All publicly available tariffs without any customer data.", useReturnTypeSchema = true),
		@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = ProblemDetails.class)))
	})
	ResponseEntity<TariffsResponse> getTariffs(
		@Parameter(name = "municipalityId", description = "Municipality id", example = "2281") @PathVariable @ValidMunicipalityId final String municipalityId) {
		return cached(tariffService.getTariffs());
	}

	@GetMapping(path = "/{id}", produces = APPLICATION_JSON_VALUE)
	@Operation(operationId = "GetTariffById", summary = "Get grid tariff for the provided id.", responses = {
		@ApiResponse(responseCode = "200", description = "Single grid tariff object.", useReturnTypeSchema = true),
		@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = ProblemDetails.class))),
		@ApiResponse(responseCode = "404", description = "Not Found", content = @Content(mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = ProblemDetails.class)))
	})
	ResponseEntity<TariffResponse> getTariffById(
		@Parameter(name = "municipalityId", description = "Municipality id", example = "2281") @PathVariable @ValidMunicipalityId final String municipalityId,
		@Parameter(name = "id", description = "Unique identifier for a tariff", example = "a8855fe8-775d-5041-beae-5aeb0ddfdd34") @PathVariable @ValidUuid final String id) {
		return cached(tariffService.getTariff(id));
	}

	@PostMapping(path = "/search", consumes = APPLICATION_JSON_VALUE, produces = APPLICATION_JSON_VALUE)
	@Operation(operationId = "SearchTariffs", summary = "Search for grid tariffs matching provided search parameters.", description = "Not implemented by this server, always responds with 501 Not Implemented.", responses = {
		@ApiResponse(responseCode = "200", description = "Tariffs matching the search criteria and mapping between tariff and search parameters.", useReturnTypeSchema = true),
		@ApiResponse(responseCode = "501", description = "Not Implemented", content = @Content(mediaType = APPLICATION_JSON_VALUE, schema = @Schema(implementation = ProblemDetails.class)))
	})
	ResponseEntity<TariffsSearchResponse> searchTariffs(
		@Parameter(name = "municipalityId", description = "Municipality id", example = "2281") @PathVariable @ValidMunicipalityId final String municipalityId,
		@RequestBody(required = false) final TariffsSearchRequest request) {
		throw notImplemented();
	}
}
