package se.sundsvall.tariffs.service;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import se.sundsvall.tariffs.api.exception.TariffApiException;
import se.sundsvall.tariffs.api.model.CalendarPattern;
import se.sundsvall.tariffs.api.model.InfoResponse;
import se.sundsvall.tariffs.api.model.Tariff;
import se.sundsvall.tariffs.api.model.TariffResponse;
import se.sundsvall.tariffs.api.model.TariffsResponse;
import se.sundsvall.tariffs.integration.data.TariffDataRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@ExtendWith(MockitoExtension.class)
class TariffServiceTest {

	private static final String TARIFF_ID = "a8855fe8-775d-5041-beae-5aeb0ddfdd34";

	@Mock
	private TariffDataRepository tariffDataRepositoryMock;

	@InjectMocks
	private TariffService tariffService;

	@Test
	void getInfo() {
		final var info = new InfoResponse("Grid Tariff API", "0.4.0", "0.4.0-r1", "2026-11-27T10:30:00+01:00", "Sundsvall Elnät AB", "Europe/Stockholm", null);
		when(tariffDataRepositoryMock.getInfo()).thenReturn(info);

		assertThat(tariffService.getInfo()).isSameAs(info);
		verify(tariffDataRepositoryMock).getInfo();
		verifyNoMoreInteractions(tariffDataRepositoryMock);
	}

	@Test
	void getTariffs() {
		final var tariffs = new TariffsResponse(List.of(createTariff()), List.of());
		when(tariffDataRepositoryMock.getTariffs()).thenReturn(tariffs);

		assertThat(tariffService.getTariffs()).isSameAs(tariffs);
		verify(tariffDataRepositoryMock).getTariffs();
		verifyNoMoreInteractions(tariffDataRepositoryMock);
	}

	@Test
	void getTariff() {
		final var tariff = createTariff();
		final var calendarPattern = new CalendarPattern("mandag-fredag", "P1W", List.of(1, 2, 3, 4, 5), null);
		when(tariffDataRepositoryMock.findTariffById(TARIFF_ID)).thenReturn(Optional.of(tariff));
		when(tariffDataRepositoryMock.getTariffs()).thenReturn(new TariffsResponse(List.of(tariff), List.of(calendarPattern)));

		assertThat(tariffService.getTariff(TARIFF_ID)).isEqualTo(new TariffResponse(tariff, List.of(calendarPattern)));
		verify(tariffDataRepositoryMock).findTariffById(TARIFF_ID);
		verify(tariffDataRepositoryMock).getTariffs();
		verifyNoMoreInteractions(tariffDataRepositoryMock);
	}

	@Test
	void getTariffNotFound() {
		when(tariffDataRepositoryMock.findTariffById(TARIFF_ID)).thenReturn(Optional.empty());

		assertThatThrownBy(() -> tariffService.getTariff(TARIFF_ID))
			.isInstanceOfSatisfying(TariffApiException.class, e -> {
				assertThat(e.getStatus()).isEqualTo(NOT_FOUND);
				assertThat(e.getMessage()).isEqualTo("No tariff with id '%s' could be found.".formatted(TARIFF_ID));
			});
	}

	private static Tariff createTariff() {
		return new Tariff(TARIFF_ID, "Säkringsabonnemang 16 A", null, "2026-11-27T10:30:00+01:00", null, "Europe/Stockholm", "Sundsvall Elnät AB", "556502-7223", "natavgift.sakring.16", "consumption", "P1M",
			null, null, null);
	}
}
