package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects;


import java.math.BigDecimal;
import java.util.Set;

public record Energy(BigDecimal amount, String unit) {
	private static final Set<String> ALLOWED_UNITS = Set.of(
			"KWH",
			"WH"
	);
	public Energy{
		if (amount.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Energy amount must be non-negative");
		}
		if (unit == null || !ALLOWED_UNITS.contains(unit)) {
			throw new IllegalArgumentException("Energy unit must be one of KWH or WH");
		}
	}
}
