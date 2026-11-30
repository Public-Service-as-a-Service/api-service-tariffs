package se.sundsvall.tariffs.configuration;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import se.sundsvall.tariffs.integration.data.TariffDataProperties;

@Configuration
@EnableConfigurationProperties(TariffDataProperties.class)
class WebConfiguration implements WebMvcConfigurer {

	/**
	 * The Eltariff API is public and readable without authentication. Allow browser based clients to read it
	 * (Access-Control-Allow-Origin: *), as recommended by the specification.
	 */
	@Override
	public void addCorsMappings(final CorsRegistry registry) {
		registry.addMapping("/**")
			.allowedOrigins("*")
			.allowedMethods("GET", "POST");
	}
}
