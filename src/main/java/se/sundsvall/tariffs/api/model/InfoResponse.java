package se.sundsvall.tariffs.api.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

@JsonInclude(NON_NULL)
@Schema(description = "Information about the API implementation.")
public record InfoResponse(

	@Schema(requiredMode = REQUIRED, description = "Name of the implemented API.", example = "Grid Tariff API") String name,

	@Schema(requiredMode = REQUIRED, description = "Version of the implemented API specification.", example = "0.4.0") String apiVersion,

	@Schema(requiredMode = REQUIRED, description = "Version of the implementation.", example = "0.4.0-r1") String implementationVersion,

	@Schema(requiredMode = REQUIRED, format = "date-time", description = "Timestamp that defines when the tariff data in /tariffs was last updated.", example = "2026-11-27T10:30:00+01:00") String tariffDataLastUpdated,

	@Schema(requiredMode = REQUIRED, description = "Name of the company or organization operating this server.", example = "Sundsvall Elnät AB") String operator,

	@Schema(requiredMode = REQUIRED, description = "Time zone as described in the IANA Time Zone Database.", example = "Europe/Stockholm") String timeZone,

	@Schema(description = "URL to the identity provider server which provides access tokens.") String identityProviderUrl) {
}
