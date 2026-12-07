package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
public class ChargingSession extends AbstractDomainAggregateRoot<ChargingSession> {
	private Long id;
	private Long stationId;
	private String vehiclePlate;
	private Energy requestedEnergy;
	private SessionStatus sessionStatus;
	private LocalDateTime requestedAt;
	
	public ChargingSession(Long id, Long stationId, String vehiclePlate, Energy requestedEnergy, SessionStatus sessionStatus, LocalDateTime requestedAt) {
		this.id = id;
		this.stationId = stationId;
		this.vehiclePlate = vehiclePlate;
		this.requestedEnergy = requestedEnergy;
		this.sessionStatus = sessionStatus;
		this.requestedAt = requestedAt;
	}
	
	public ChargingSession create(Long stationId, String vehiclePlate, Energy requestedEnergy, SessionStatus sessionStatus, LocalDateTime requestedAt) {
		if (!Objects.equals(vehiclePlate, "^[A-Z]{3}[0-9]{3}$")) {
			throw new IllegalArgumentException("Vehicle plate must match the pattern ABC123 where ABC are uppercase letters and 123 are digits");
		}
		if (requestedEnergy == null) {
			throw new IllegalArgumentException("Requested energy cannot be null");
		}
		if (sessionStatus == null) {
			throw new IllegalArgumentException("Session status cannot be null");
		}
		if (requestedAt == null) {
			throw new IllegalArgumentException("Requested at timestamp cannot be null");
		}
		return new ChargingSession(null, stationId, vehiclePlate, requestedEnergy, SessionStatus.PENDING, LocalDateTime.now());
	}
	
	public static ChargingSession reconstitute(Long id, Long stationId, String vehiclePlate, Energy requestedEnergy, SessionStatus sessionStatus, LocalDateTime requestedAt) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Id must be positive");
		}
		return new ChargingSession(id, stationId, vehiclePlate, requestedEnergy, sessionStatus, requestedAt);
	}
	
	public ChargingSession update(Long stationId, String vehiclePlate, Energy requestedEnergy, SessionStatus sessionStatus, LocalDateTime requestedAt) {
		if (id == null || id <= 0) {
			throw new IllegalStateException("Cannot update a ChargingSession without a valid id");
		}
		if (requestedEnergy == null) {
			throw new IllegalArgumentException("Requested energy cannot be null");
		}
		if (sessionStatus == null) {
			throw new IllegalArgumentException("Session status cannot be null");
		}
		if (requestedAt == null) {
			throw new IllegalArgumentException("Requested at timestamp cannot be null");
		}
		return new ChargingSession(id, stationId, vehiclePlate, requestedEnergy, sessionStatus, requestedAt);
	}
}
