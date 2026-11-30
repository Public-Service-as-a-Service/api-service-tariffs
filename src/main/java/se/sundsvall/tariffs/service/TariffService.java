package se.sundsvall.tariffs.service;

import org.springframework.stereotype.Service;
import se.sundsvall.tariffs.api.exception.TariffApiException;
import se.sundsvall.tariffs.api.model.InfoResponse;
import se.sundsvall.tariffs.api.model.TariffResponse;
import se.sundsvall.tariffs.api.model.TariffsResponse;
import se.sundsvall.tariffs.integration.data.TariffDataRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class TariffService {

	private final TariffDataRepository tariffDataRepository;

	public TariffService(final TariffDataRepository tariffDataRepository) {
		this.tariffDataRepository = tariffDataRepository;
	}

	public InfoResponse getInfo() {
		return tariffDataRepository.getInfo();
	}

	public TariffsResponse getTariffs() {
		return tariffDataRepository.getTariffs();
	}

	public TariffResponse getTariff(final String id) {
		return tariffDataRepository.findTariffById(id)
			.map(tariff -> new TariffResponse(tariff, tariffDataRepository.getTariffs().calendarPatterns()))
			.orElseThrow(() -> new TariffApiException(NOT_FOUND, "No tariff with id '%s' could be found.".formatted(id)));
	}
}
