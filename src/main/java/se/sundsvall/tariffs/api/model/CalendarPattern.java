package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "A pattern of calendar events.")
public record CalendarPattern(

	@Schema(requiredMode = REQUIRED, description = "Reference to be used to identify this CalendarPattern from an ActivePeriod object.", example = "weekdays") String reference,

	@Schema(requiredMode = REQUIRED, format = "duration", description = "A time duration in ISO 8601 duration format.", example = "P1W") String frequency,

	@Schema(description = "Days in the pattern (1 = Monday ... 7 = Sunday for a weekly frequency).") List<Integer> days,

	@Schema(description = "Dates in the pattern, in ISO 8601 format.") List<String> dates) {
}
