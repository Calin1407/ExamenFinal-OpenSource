package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.entities;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
		name = "charging_sessions"
)
@Getter
@Setter
public class ChargingSessionEntity extends AuditableAbstractPersistenceEntity {
	@Column(name = "session_id", nullable = false, length = 36)
	private String sessionId;
	
	@Column(name = "station_id", nullable = false)
	private Long stationId;
	
	@Column(name = "vehicle_plate", nullable = false, length = 10)
	private String vehiclePlate;
	
	@Embedded
	private Energy requestedEnergy;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "session_status", nullable = false, length = 10)
	private SessionStatus sessionStatus;
	
	@Column(name = "requested_at", nullable = false)
	private LocalDateTime requestedAt;
}
