package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.commands;

import java.math.BigDecimal;

public record CreateChargingSessionCommand(
		Long stationId,
		String vehiclePlate,
		BigDecimal requestedEnergyAmount,
		String requestedEnergyUnit
) {
}
