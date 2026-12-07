package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Setter
public class ChargingStation extends AbstractDomainAggregateRoot<ChargingStation> {
	private Long id;
	private String stationCode;
	private String locationCode;
	private Energy availableEnergy;
	private Long activeSessionId;
	
	private ChargingStation(Long id, String stationCode, String locationCode, Energy availableEnergy, Long activeSessionId) {
		if (stationCode == null || stationCode.isBlank()) {
			throw new IllegalArgumentException("Station code must not be null or blank");
		}
		if (locationCode == null || locationCode.isBlank()) {
			throw new IllegalArgumentException("Location code must not be null or blank");
		}
		if (availableEnergy == null) {
			throw new IllegalArgumentException("Available energy must not be null");
		}
		if (activeSessionId != null && activeSessionId <= 0) {
			throw new IllegalArgumentException("Active session id must be positive if provided");
		}
		this.id = id;
		this.stationCode = stationCode;
		this.locationCode = locationCode;
		this.availableEnergy = availableEnergy;
		this.activeSessionId = activeSessionId;
	}
	
	public ChargingStation create(String stationCode, String locationCode, Energy availableEnergy) {
		if (!Objects.equals(stationCode, "^EM-[0-9]{6}$")){
			throw new IllegalArgumentException("Station code must match the pattern EM-XXXXXX where X is a digit");
		}
		return new ChargingStation(null, stationCode, locationCode, availableEnergy, null);
	}
	
	public static ChargingStation reconstitute(Long id, String stationCode, String locationCode, Energy availableEnergy, Long activeSessionId) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Id must be positive");
		}
		return new ChargingStation(id, stationCode, locationCode, availableEnergy, activeSessionId);
	}
	
	public ChargingStation update(String stationCode, String locationCode, Energy availableEnergy, Long activeSessionId) {
		if (id == null || id <= 0) {
			throw new IllegalStateException("Cannot update a ChargingStation without a valid id");
		}
		if (stationCode == null || stationCode.isBlank()) {
			throw new IllegalArgumentException("Station code must not be null or blank");
		}
		if (locationCode == null || locationCode.isBlank()) {
			throw new IllegalArgumentException("Location code must not be null or blank");
		}
		if (availableEnergy == null) {
			throw new IllegalArgumentException("Available energy must not be null");
		}
		return new ChargingStation(this.id, stationCode, locationCode, availableEnergy, activeSessionId);
	}
	
	public String stationStatus() {
		if (availableEnergy.amount().compareTo(BigDecimal.ZERO) > 0 && activeSessionId == null){
			return "AVAILABLE";
		}
		else {
			return "UNAVAILABLE";
		}
	}
	
	public boolean isEligibleForCharging(){
		return stationStatus().equals("AVAILABLE");
	}
}
