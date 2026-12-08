package se.sundsvall.tariffs.api;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import se.sundsvall.tariffs.Application;
import se.sundsvall.tariffs.api.exception.TariffApiException;
import se.sundsvall.tariffs.api.model.CalendarPattern;
import se.sundsvall.tariffs.api.model.InfoResponse;
import se.sundsvall.tariffs.api.model.ProblemDetails;
import se.sundsvall.tariffs.api.model.Tariff;
import se.sundsvall.tariffs.api.model.TariffResponse;
import se.sundsvall.tariffs.api.model.TariffsResponse;
import se.sundsvall.tariffs.service.TariffService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.springframework.http.HttpHeaders.CACHE_CONTROL;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@AutoConfigureWebTestClient
@SpringBootTest(classes = Application.class, webEnvironment = RANDOM_PORT)
@ActiveProfiles("junit")
class TariffResourceTest {

	private static final String BASE_PATH = "/2281";
	private static final String TARIFF_ID = "90ca9717-5c08-52ee-988f-65a225067623";

	@MockitoBean
	private TariffService tariffServiceMock;

	@Autowired
	private WebTestClient webTestClient;

	@Test
	void getInfo() {
		final var info = new InfoResponse("Grid Tariff API", "0.4.0", "0.4.0-r1", "2026-11-27T10:30:00+01:00", "Sundsvall Elnät AB", "Europe/Stockholm", null);
		when(tariffServiceMock.getInfo()).thenReturn(info);

		final var response = webTestClient.get().uri(BASE_PATH + "/info")
			.exchange()
			.expectStatus().isOk()
			.expectHeader().contentType(APPLICATION_JSON)
			.expectHeader().valueEquals(CACHE_CONTROL, "max-age=3600, public")
			.expectBody(InfoResponse.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isEqualTo(info);
		verify(tariffServiceMock).getInfo();
		verifyNoMoreInteractions(tariffServiceMock);
	}

	@Test
	void getTariffs() {
		final var tariffs = new TariffsResponse(List.of(createTariff()), List.of(createCalendarPattern()));
		when(tariffServiceMock.getTariffs()).thenReturn(tariffs);

		final var response = webTestClient.get().uri(BASE_PATH + "/tariffs")
			.header("Origin", "https://example.com")
			.exchange()
			.expectStatus().isOk()
			.expectHeader().contentType(APPLICATION_JSON)
			.expectHeader().valueEquals("Access-Control-Allow-Origin", "*")
			.expectBody(TariffsResponse.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isEqualTo(tariffs);
		verify(tariffServiceMock).getTariffs();
		verifyNoMoreInteractions(tariffServiceMock);
	}

	@Test
	void getTariffById() {
		final var tariff = new TariffResponse(createTariff(), List.of(createCalendarPattern()));
		when(tariffServiceMock.getTariff(TARIFF_ID)).thenReturn(tariff);

		final var response = webTestClient.get().uri(BASE_PATH + "/tariffs/" + TARIFF_ID)
			.exchange()
			.expectStatus().isOk()
			.expectHeader().contentType(APPLICATION_JSON)
			.expectBody(TariffResponse.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isEqualTo(tariff);
		verify(tariffServiceMock).getTariff(TARIFF_ID);
		verifyNoMoreInteractions(tariffServiceMock);
	}

	@Test
	void getTariffByIdNotFound() {
		when(tariffServiceMock.getTariff(TARIFF_ID)).thenThrow(new TariffApiException(NOT_FOUND, "No tariff with id '%s' could be found.".formatted(TARIFF_ID)));

		final var response = webTestClient.get().uri(BASE_PATH + "/tariffs/" + TARIFF_ID)
			.exchange()
			.expectStatus().isNotFound()
			.expectHeader().contentType(APPLICATION_JSON)
			.expectBody(ProblemDetails.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isEqualTo(new ProblemDetails(404, "Not Found", "No tariff with id '%s' could be found.".formatted(TARIFF_ID), BASE_PATH + "/tariffs/" + TARIFF_ID));
	}

	@Test
	void searchTariffsIsNotImplemented() {
		final var response = webTestClient.post().uri(BASE_PATH + "/tariffs/search")
			.contentType(APPLICATION_JSON)
			.bodyValue("{\"meteringPointIds\":[\"735999109000000006\"]}")
			.exchange()
			.expectStatus().isEqualTo(501)
			.expectHeader().contentType(APPLICATION_JSON)
			.expectBody(ProblemDetails.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isEqualTo(new ProblemDetails(501, "Not Implemented", "The request method is not yet implemented on this server.", BASE_PATH + "/tariffs/search"));
		verifyNoInteractions(tariffServiceMock);
	}

	@Test
	void getPricesIsNotImplemented() {
		final var response = webTestClient.get().uri(BASE_PATH + "/prices?product=natavgift.effekt.lsp")
			.exchange()
			.expectStatus().isEqualTo(501)
			.expectHeader().contentType(APPLICATION_JSON)
			.expectBody(ProblemDetails.class)
			.returnResult()
			.getResponseBody();

		assertThat(response).isEqualTo(new ProblemDetails(501, "Not Implemented", "The request method is not yet implemented on this server.", BASE_PATH + "/prices"));
		verifyNoInteractions(tariffServiceMock);
	}

	private static Tariff createTariff() {
		return new Tariff(TARIFF_ID, "Säkringsabonnemang 16 A", null, "2026-11-27T10:30:00+01:00", null, "Europe/Stockholm", "Sundsvall Elnät AB", "556502-7223", "natavgift.sakring.16", "consumption", "P1M",
			null, null, null);
	}

	private static CalendarPattern createCalendarPattern() {
		return new CalendarPattern("mandag-fredag", "P1W", List.of(1, 2, 3, 4, 5), null);
	}
}
