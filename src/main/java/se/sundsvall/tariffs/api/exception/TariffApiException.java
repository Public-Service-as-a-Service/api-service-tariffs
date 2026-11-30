package se.sundsvall.tariffs.api.exception;

import org.springframework.http.HttpStatus;

/**
 * Exception that is translated to a ProblemDetails response as defined by the Eltariff API specification.
 */
public class TariffApiException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public static final String NOT_IMPLEMENTED_DETAIL = "The request method is not yet implemented on this server.";

	private final HttpStatus status;

	public TariffApiException(final HttpStatus status, final String detail) {
		super(detail);
		this.status = status;
	}

	public static TariffApiException notImplemented() {
		return new TariffApiException(HttpStatus.NOT_IMPLEMENTED, NOT_IMPLEMENTED_DETAIL);
	}

	public HttpStatus getStatus() {
		return status;
	}
}
