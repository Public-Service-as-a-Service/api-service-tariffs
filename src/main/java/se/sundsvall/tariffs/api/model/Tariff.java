package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "Information about the tariff that are static and does not change during at least a month.")
public record Tariff(

	@Schema(requiredMode = REQUIRED, format = "uuid", example = "216783ff-5dda-4c38-b491-d6f0fcee9a9b") String id,

	@Schema(requiredMode = REQUIRED, description = "Descriptive short name of the grid tariff.", example = "Säkringsabonnemang 16 A") String name,

	@Schema(description = "Detailed description of the grid tariff.") String description,

	@Schema(requiredMode = REQUIRED, format = "date-time", description = "Date-time in ISO 8601 / RFC 3339 style with required numeric offset.", example = "2026-11-27T10:30:00+01:00") String published,

	@Schema(requiredMode = REQUIRED) DateInterval validPeriod,

	@Schema(requiredMode = REQUIRED, description = "Time zone as described in the IANA Time Zone Database.", example = "Europe/Stockholm") String timeZone,

	@Schema(requiredMode = REQUIRED, description = "Name of the grid company.", example = "Sundsvall Elnät AB") String companyName,

	@Schema(requiredMode = REQUIRED, description = "Organization number and unique identifier of the grid company.", example = "556502-7223") String companyOrgNo,

	@Schema(requiredMode = REQUIRED, description = "A persistent and unique (on company level) reference to identify a given product during its entire lifecycle.", example = "natavgift.sakring.16") String product,

	@Schema(requiredMode = REQUIRED, description = "Indicates if this is a tariff for consumption or production.", allowableValues = {
		"consumption", "production"
	}, example = "consumption") String direction,

	@Schema(format = "duration", description = "Informational only: the period between invoices, if it is fixed for the tariff.", example = "P1M") String billingPeriod,

	FixedPrice fixedPrice,

	EnergyPrice energyPrice,

	PowerPrice powerPrice) {
}
