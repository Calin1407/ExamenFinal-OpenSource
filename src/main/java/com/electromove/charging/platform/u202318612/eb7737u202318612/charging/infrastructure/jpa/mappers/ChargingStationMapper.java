package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.mappers;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingStation;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.entities.ChargingStationEntity;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ChargingStationMapper{
	public static ChargingStationEntity toDomain(ChargingStation domain){
		if (domain == null) {
			return null;
		}
		var entity = new ChargingStationEntity();
		entity.setId(domain.getId());
		entity.setStationCode(domain.getStationCode());
		entity.setLocationCode(domain.getLocationCode());
		entity.setAvailableEnergy(new Energy(
					domain.getAvailableEnergy().amount(),
					domain.getAvailableEnergy().unit()
				)
		);
		entity.setActiveSessionId(domain.getActiveSessionId());
		return entity;
	}
	
	public static ChargingStation toEntity(ChargingStationEntity entity){
		if (entity == null) {
			return null;
		}
		return ChargingStation.reconstitute(
				entity.getId(),
				entity.getStationCode(),
				entity.getLocationCode(),
				new Energy(
					entity.getAvailableEnergy().amount(),
					entity.getAvailableEnergy().unit()
				),
				entity.getActiveSessionId()
		);
	}
}
