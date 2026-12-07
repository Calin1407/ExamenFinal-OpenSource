package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.seeding;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.entities.ChargingStationEntity;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.repositories.ChargingStationRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Persistence seeding class for charging stations
 */
@Component
public class ChargingStationSeeding implements ApplicationRunner {

	private final ChargingStationRepository chargingStationRepository;

	public ChargingStationSeeding(ChargingStationRepository chargingStationRepository) {
		this.chargingStationRepository = chargingStationRepository;
	}

	@Override
	public void run(@NonNull ApplicationArguments args) {
		seed(1L, "EM-200001", "LIM01", new BigDecimal("80"), "KWH");
		seed(2L, "EM-200002", "LIM02", new BigDecimal("120000"), "WH");
		seed(3L, "EM-200003", "LIM03", BigDecimal.ZERO, "KWH");
		seed(4L, "EM-200004", "LIM04", new BigDecimal("65.5"), "KWH");
	}

	private void seed(Long id, String stationCode, String locationCode, BigDecimal amount, String unit) {
		if (chargingStationRepository.existsByStationCode(stationCode)) {
			return;
		}

		var station = new ChargingStationEntity();
		if (!chargingStationRepository.existsById(id)) {
			station.setId(id);
		}
		station.setStationCode(stationCode);
		station.setLocationCode(locationCode);
		station.setAvailableEnergy(new Energy(amount, unit));
		station.setActiveSessionId(null);
		chargingStationRepository.save(station);
	}
}
