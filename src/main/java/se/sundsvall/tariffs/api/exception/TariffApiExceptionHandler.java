package se.sundsvall.tariffs.api.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import se.sundsvall.tariffs.api.model.ProblemDetails;

import static org.springframework.http.MediaType.APPLICATION_JSON;

/**
 * Renders {@link TariffApiException} as the ProblemDetails format required by the Eltariff API, i.e. with content type
 * application/json (and not application/problem+json as the default dept44 problem handling does).
 */
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TariffApiExceptionHandler {

	@ExceptionHandler(TariffApiException.class)
	public ResponseEntity<ProblemDetails> handleTariffApiException(final TariffApiException exception, final HttpServletRequest request) {
		final var status = exception.getStatus();
		return ResponseEntity.status(status)
			.contentType(APPLICATION_JSON)
			.body(new ProblemDetails(status.value(), status.getReasonPhrase(), exception.getMessage(), request.getRequestURI()));
	}
}
