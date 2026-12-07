package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.SessionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ChargingSessionResource(
        Long id,
        Long stationId,
        String vehiclePlate,
        BigDecimal requestedEnergyAmount,
        String requestedEnergyUnit,
        SessionStatus sessionStatus,
        LocalDateTime requestedAt
) {
}

