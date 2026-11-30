package se.sundsvall.tariffs.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import se.sundsvall.dept44.problem.violations.ConstraintViolationProblem;
import se.sundsvall.dept44.problem.violations.Violation;
import se.sundsvall.tariffs.Application;
import se.sundsvall.tariffs.service.TariffService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.springframework.http.HttpStatus.BAD_REQUEST;

@AutoConfigureWebTestClient
@SpringBootTest(classes = Application.class, webEnvironment = RANDOM_PORT)
@ActiveProfiles("junit")
class TariffResourceFailuresTest {

	@MockitoBean
	private TariffService tariffServiceMock;

	@Autowired
	private WebTestClient webTestClient;

	@Test
	void getTariffsInvalidMunicipalityId() {
		final var response = webTestClient.get().uri("/invalid/tariffs")
			.exchange()
			.expectStatus().isBadRequest()
			.expectBody(ConstraintViolationProblem.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getStatus()).isEqualTo(BAD_REQUEST);
		assertThat(response.getViolations())
			.extracting(Violation::field, Violation::message)
			.containsExactly(tuple("getTariffs.municipalityId", "not a valid municipality ID"));
		verifyNoInteractions(tariffServiceMock);
	}

	@Test
	void getTariffByIdInvalidId() {
		final var response = webTestClient.get().uri("/2281/tariffs/invalid")
			.exchange()
			.expectStatus().isBadRequest()
			.expectBody(ConstraintViolationProblem.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getViolations())
			.extracting(Violation::field, Violation::message)
			.containsExactly(tuple("getTariffById.id", "not a valid UUID"));
		verifyNoInteractions(tariffServiceMock);
	}

	@Test
	void getInfoInvalidMunicipalityId() {
		final var response = webTestClient.get().uri("/invalid/info")
			.exchange()
			.expectStatus().isBadRequest()
			.expectBody(ConstraintViolationProblem.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isNotNull();
		assertThat(response.getViolations())
			.extracting(Violation::field, Violation::message)
			.containsExactly(tuple("getInfo.municipalityId", "not a valid municipality ID"));
		verifyNoInteractions(tariffServiceMock);
	}
}
