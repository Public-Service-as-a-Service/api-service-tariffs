package se.sundsvall.tariffs.api;

import java.time.Duration;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;

final class ResponseUtil {

	/** The tariff data is static, let clients and proxies cache it for a while. */
	static final CacheControl CACHE_CONTROL = CacheControl.maxAge(Duration.ofHours(1)).cachePublic();

	private ResponseUtil() {}

	static <T> ResponseEntity<T> cached(final T body) {
		return ResponseEntity.ok()
			.cacheControl(CACHE_CONTROL)
			.body(body);
	}
}
