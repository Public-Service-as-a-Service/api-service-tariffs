package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "A short period of time that recurs several times during a season or other long time period.")
public record RecurringPeriod(

	@Schema(requiredMode = REQUIRED, description = "Reference to be used to identify this recurring period in a function.", example = "high") String reference,

	@Schema(requiredMode = REQUIRED, format = "duration", description = "A time duration in ISO 8601 duration format.", example = "P1D") String frequency,

	@Schema(requiredMode = REQUIRED) List<ActivePeriod> activePeriods) {
}
