package se.sundsvall.tariffs.apptest;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import se.sundsvall.dept44.test.AbstractAppTest;
import se.sundsvall.dept44.test.annotation.wiremock.WireMockAppTestSuite;
import se.sundsvall.tariffs.Application;

import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.HttpStatus.NOT_IMPLEMENTED;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * Application tests for the Eltariff API, running against the data files checked in under src/main/resources/data.
 */
@WireMockAppTestSuite(files = "classpath:/TariffsIT/", classes = Application.class)
class TariffsIT extends AbstractAppTest {

	@Test
	void test01_getInfo() {
		setupCall()
			.withServicePath("/info")
			.withHttpMethod(HttpMethod.GET)
			.withExpectedResponseStatus(OK)
			.withExpectedResponseHeader("Content-Type", java.util.List.of(APPLICATION_JSON_VALUE))
			.withExpectedResponse("response.json")
			.sendRequestAndVerifyResponse();
	}

	@Test
	void test02_getTariffs() {
		setupCall()
			.withServicePath("/tariffs")
			.withHttpMethod(HttpMethod.GET)
			.withExpectedResponseStatus(OK)
			.withExpectedResponseHeader("Content-Type", java.util.List.of(APPLICATION_JSON_VALUE))
			.withExpectedResponse("response.json")
			.sendRequestAndVerifyResponse();
	}

	@Test
	void test03_getTariffById() {
		setupCall()
			.withServicePath("/tariffs/90ca9717-5c08-52ee-988f-65a225067623")
			.withHttpMethod(HttpMethod.GET)
			.withExpectedResponseStatus(OK)
			.withExpectedResponse("response.json")
			.sendRequestAndVerifyResponse();
	}

	@Test
	void test04_getTariffByIdNotFound() {
		setupCall()
			.withServicePath("/tariffs/00000000-0000-0000-0000-000000000000")
			.withHttpMethod(HttpMethod.GET)
			.withExpectedResponseStatus(NOT_FOUND)
			.withExpectedResponseHeader("Content-Type", java.util.List.of(APPLICATION_JSON_VALUE))
			.withExpectedResponse("response.json")
			.sendRequestAndVerifyResponse();
	}

	@Test
	void test05_searchTariffsNotImplemented() {
		setupCall()
			.withServicePath("/tariffs/search")
			.withHttpMethod(HttpMethod.POST)
			.withRequest("request.json")
			.withExpectedResponseStatus(NOT_IMPLEMENTED)
			.withExpectedResponseHeader("Content-Type", java.util.List.of(APPLICATION_JSON_VALUE))
			.withExpectedResponse("response.json")
			.sendRequestAndVerifyResponse();
	}

	@Test
	void test06_getPricesNotImplemented() {
		setupCall()
			.withServicePath("/prices")
			.withHttpMethod(HttpMethod.GET)
			.withExpectedResponseStatus(NOT_IMPLEMENTED)
			.withExpectedResponseHeader("Content-Type", java.util.List.of(APPLICATION_JSON_VALUE))
			.withExpectedResponse("response.json")
			.sendRequestAndVerifyResponse();
	}
}
