package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "A time interval where 'fromIncluding' is included and the interval is up to, but excluding 'toExcluding'.")
public record ActivePeriod(

	@Schema(requiredMode = REQUIRED, description = "Time in ISO 8601 format without offset.", example = "06:00:00") String fromIncluding,

	@Schema(requiredMode = REQUIRED, description = "Time in ISO 8601 format without offset.", example = "22:00:00") String toExcluding,

	@Schema(requiredMode = REQUIRED) CalendarPatternReferences calendarPatternReferences) {
}
