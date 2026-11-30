package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;

@JsonInclude(NON_NULL)
@Schema(description = "A collection of calendar patterns that defines which days and/or dates to use for an active period.")
public record CalendarPatternReferences(

	@Schema(description = "A list of calendar patterns to be included in the active period.") List<String> include,

	@Schema(description = "A list of calendar patterns to be excluded from an active period.") List<String> exclude) {
}
