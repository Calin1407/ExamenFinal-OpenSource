package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.entities;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
		name = "charging_stations"
)
@Getter
@Setter
public class ChargingStationEntity extends AuditableAbstractPersistenceEntity {
	@Column(name = "station_code", nullable = false, length = 10)
	private String stationCode;
	
	@Column(name = "location_code", nullable = false, length = 10)
	private String locationCode;
	
	@Embedded
	private Energy availableEnergy;
	
	@Column(name = "active_session_id")
	private Long activeSessionId;
}
