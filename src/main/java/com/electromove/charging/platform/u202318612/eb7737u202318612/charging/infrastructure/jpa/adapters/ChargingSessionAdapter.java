package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.adapters;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingSession;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.repositories.IChargingSessionRepository;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.entities.ChargingSessionEntity;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.mappers.ChargingSessionMapper;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.repositories.ChargingSessionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ChargingSessionAdapter implements IChargingSessionRepository {
	private final ChargingSessionRepository chargingSessionRepository;

	public ChargingSessionAdapter(ChargingSessionRepository chargingSessionRepository) {
		this.chargingSessionRepository = chargingSessionRepository;
	}
	
	@Override
	public List<ChargingSession> findAll() {
		return List.of();
	}
	
	// Only implemented save method for now
	@Override
	public ChargingSession save(ChargingSession entity) {
		ChargingSessionEntity savedEntity = chargingSessionRepository.save(
				ChargingSessionMapper.toEntity(entity)
		);
		return ChargingSessionMapper.toDomain(savedEntity);
	}
	
	@Override
	public ChargingSession update(ChargingSession entity) {
		return null;
	}
	
	@Override
	public Optional<ChargingSession> findById(Long aLong) {
		return Optional.empty();
	}
	
	@Override
	public void deleteById(Long aLong) {
	
	}
}
