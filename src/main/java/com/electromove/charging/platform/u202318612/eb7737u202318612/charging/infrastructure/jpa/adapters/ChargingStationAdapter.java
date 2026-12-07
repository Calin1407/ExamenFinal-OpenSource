package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.adapters;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingStation;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.repositories.IChargingStationRepository;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.mappers.ChargingStationMapper;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.repositories.ChargingStationRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ChargingStationAdapter implements IChargingStationRepository {
	private final ChargingStationRepository chargingStationRepository;
	
	public ChargingStationAdapter(ChargingStationRepository chargingStationRepository) {
		this.chargingStationRepository = chargingStationRepository;
	}
	
	
	// Only implemented findAll method for now
	@Override
	public List<ChargingStation> findAll() {
		return chargingStationRepository.findAll().stream()
				       .map(ChargingStationMapper::toEntity)
				       .toList();
	}
	
	@Override
	public ChargingStation save(ChargingStation entity) {
		return null;
	}
	
	@Override
	public ChargingStation update(ChargingStation entity) {
		return null;
	}
	
	@Override
	public Optional<ChargingStation> findById(Long aLong) {
		return Optional.empty();
	}
	
	@Override
	public void deleteById(Long aLong) {
	
	}
}
