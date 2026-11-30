package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "Error description according to the ProblemDetails format of the Eltariff API specification.")
public record ProblemDetails(

	@Schema(requiredMode = REQUIRED, format = "int32", description = "HTTP status code of the error.", example = "501") Integer status,

	@Schema(requiredMode = REQUIRED, description = "A short, human-readable summary of the problem.", example = "Not Implemented") String title,

	@Schema(description = "A detailed message explaining the error.", example = "The request method is not yet implemented on this server.") String detail,

	@Schema(description = "The called path.", example = "/2281/prices") String instance) {
}
