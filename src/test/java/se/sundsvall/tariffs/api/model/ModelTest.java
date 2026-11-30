package se.sundsvall.tariffs.api.model;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;

class ModelTest {

	private static final JsonMapper JSON_MAPPER = JsonMapper.builder().build();

	@Test
	void spotPriceSettings() {
		final var bean = new SpotPriceSettings(new BigDecimal("1.25"), "SEK");

		assertThat(bean.multiplier()).isEqualByComparingTo("1.25");
		assertThat(bean.currency()).isEqualTo("SEK");
		assertThat(JSON_MAPPER.readValue(JSON_MAPPER.writeValueAsString(bean), SpotPriceSettings.class)).isEqualTo(bean);
	}

	@Test
	void tariffsSearchRequestAndResponse() {
		final var request = new TariffsSearchRequest(List.of("735999109000000006"));
		final var mapping = new TariffMapping("a8855fe8-775d-5041-beae-5aeb0ddfdd34", List.of("735999109000000006"));
		final var response = new TariffsSearchResponse(List.of(), List.of(mapping));

		assertThat(request.meteringPointIds()).containsExactly("735999109000000006");
		assertThat(mapping.tariffId()).isEqualTo("a8855fe8-775d-5041-beae-5aeb0ddfdd34");
		assertThat(mapping.meteringPointIds()).containsExactly("735999109000000006");
		assertThat(response.tariffs()).isEmpty();
		assertThat(response.mappings()).containsExactly(mapping);
		assertThat(JSON_MAPPER.readValue(JSON_MAPPER.writeValueAsString(response), TariffsSearchResponse.class)).isEqualTo(response);
	}

	@Test
	void nullValuesAreNotSerialized() {
		final var json = JSON_MAPPER.writeValueAsString(new ProblemDetails(501, "Not Implemented", null, null));

		assertThat(json).isEqualTo("{\"status\":501,\"title\":\"Not Implemented\"}");
	}
}
