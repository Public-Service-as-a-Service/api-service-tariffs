package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "A date only interval where 'fromIncluding' is included and the interval is up until, but excluding, 'toExcluding'.")
public record DateInterval(

	@Schema(requiredMode = REQUIRED, format = "date", description = "Date in ISO 8601 format.", example = "2026-01-01") String fromIncluding,

	@Schema(requiredMode = REQUIRED, format = "date", description = "Date in ISO 8601 format.", example = "2027-01-01") String toExcluding) {
}
