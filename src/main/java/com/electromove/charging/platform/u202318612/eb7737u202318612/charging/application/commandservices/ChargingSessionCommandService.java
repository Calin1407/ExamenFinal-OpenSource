package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.commandservices;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingSession;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.Result;

public interface ChargingSessionCommandService {
	Result<ChargingSession, ApplicationError> handle(CreateChargingSessionCommand command);
}
