package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.mappers;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingSession;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.entities.ChargingSessionEntity;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ChargingSessionMapper {
	public static ChargingSessionEntity toEntity(ChargingSession domain){
		if (domain == null) {
			return null;
		}
		var entity = new ChargingSessionEntity();
		entity.setId(domain.getId());
		entity.setVehiclePlate(domain.getVehiclePlate());
		entity.setRequestedEnergy(domain.getRequestedEnergy());
		entity.setSessionStatus(domain.getSessionStatus());
		entity.setRequestedAt(domain.getRequestedAt());
		return entity;
	}
	
	public static ChargingSession toDomain(ChargingSessionEntity entity){
		if (entity == null) {
			return null;
		}
		return ChargingSession.reconstitute(
				entity.getId(),
				entity.getStationId(),
				entity.getVehiclePlate(),
				new Energy(entity.getRequestedEnergy().amount(), entity.getRequestedEnergy().unit()),
				entity.getSessionStatus(),
				entity.getRequestedAt()
		);
	}
}
