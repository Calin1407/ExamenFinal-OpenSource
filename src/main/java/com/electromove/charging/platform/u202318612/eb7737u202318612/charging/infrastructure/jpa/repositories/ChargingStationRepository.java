package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.repositories;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.entities.ChargingStationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChargingStationRepository extends JpaRepository<ChargingStationEntity, Long> {
	Optional<ChargingStationEntity> findByStationCode(String stationCode);

	boolean existsByStationCode(String stationCode);
}