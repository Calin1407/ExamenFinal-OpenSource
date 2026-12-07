package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.infrastructure.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnergyEmbeddable {
	@Column(name = "amount", nullable = false)
	private Double amount;
	
	@Column(name = "unit", nullable = false, length = 5)
	private String unit;
}
