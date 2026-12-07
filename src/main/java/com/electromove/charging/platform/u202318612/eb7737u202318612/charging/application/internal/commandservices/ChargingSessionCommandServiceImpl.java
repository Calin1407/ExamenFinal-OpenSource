package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.internal.commandservices;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingSession;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.repositories.IChargingSessionRepository;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.Result;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;

@Service
public class ChargingSessionCommandServiceImpl implements ChargingSessionCommandService {
	private static final Set<String> ENERGY_UNITS = Set.of("KWH", "WH");

	private final IChargingSessionRepository chargingSessionRepository;

	public ChargingSessionCommandServiceImpl(IChargingSessionRepository chargingSessionRepository) {
		this.chargingSessionRepository = chargingSessionRepository;
	}

	@Override
	public Result<ChargingSession, ApplicationError> handle(CreateChargingSessionCommand command) {
		if (command == null) {
			return Result.failure(ApplicationError.validationError("request", "Request cannot be null"));
		}
		if (command.stationId() == null || command.stationId() <= 0) {
			return Result.failure(ApplicationError.validationError("stationId", "Station id must be positive"));
		}
		if (command.vehiclePlate() == null || !command.vehiclePlate().matches("[A-Z]{3}[0-9]{3}")) {
			return Result.failure(ApplicationError.validationError(
					"vehiclePlate",
					"Vehicle plate must match the pattern ABC123"
			));
		}
		if (command.requestedEnergyAmount() == null || command.requestedEnergyAmount().signum() < 0) {
			return Result.failure(ApplicationError.validationError(
					"requestedEnergyAmount",
					"Requested energy must be a non-negative number"
			));
		}
		if (command.requestedEnergyUnit() == null || !ENERGY_UNITS.contains(command.requestedEnergyUnit())) {
			return Result.failure(ApplicationError.validationError(
					"requestedEnergyUnit",
					"Energy unit must be one of KWH or WH"
			));
		}

		var session = new ChargingSession(
				null,
				command.stationId(),
				command.vehiclePlate(),
				new Energy(command.requestedEnergyAmount(), command.requestedEnergyUnit()),
				SessionStatus.PENDING,
				LocalDateTime.now()
		);
		return Result.success(chargingSessionRepository.save(session));
	}
}
