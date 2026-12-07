package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.resources;

import java.math.BigDecimal;

public record CreateChargingSessionResource(
        Long stationId,
        String vehiclePlate,
        BigDecimal requestedEnergyAmount,
        String requestedEnergyUnit
) {
}

