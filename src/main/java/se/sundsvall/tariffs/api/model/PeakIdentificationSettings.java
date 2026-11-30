package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "Settings that defines how to identify a power peak during a peak reset period.")
public record PeakIdentificationSettings(

	@Schema(requiredMode = REQUIRED, description = "A pseudo code function that describes how to identify a power peak for one power price component.", example = "peak(main)") String peakFunction,

	@Schema(requiredMode = REQUIRED, format = "duration", description = "The period over which power peaks are collected and billed.", example = "P1M") String peakResetPeriod,

	@Schema(requiredMode = REQUIRED, format = "duration", description = "The period within which a single peak is identified.", example = "P1M") String peakSelectionPeriod,

	@Schema(requiredMode = REQUIRED, format = "duration", description = "The length of one peak.", example = "PT1H") String peakDuration,

	@Schema(requiredMode = REQUIRED, description = "The number of highest peaks within the peakResetPeriod that are averaged to give the peak used for billing.", example = "1") Integer numberOfPeaksForAverageCalculation) {
}
