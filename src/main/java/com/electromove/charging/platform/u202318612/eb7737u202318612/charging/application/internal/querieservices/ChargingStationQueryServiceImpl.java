package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.internal.querieservices;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.queries.GetChargingStationsQuery;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.querieservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingStation;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.repositories.IChargingStationRepository;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.Result;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChargingStationQueryServiceImpl implements ChargingStationQueryService {
	private final IChargingStationRepository chargingStationRepository;

	public ChargingStationQueryServiceImpl(IChargingStationRepository chargingStationRepository) {
		this.chargingStationRepository = chargingStationRepository;
	}

	@Override
	public Result<List<ChargingStation>, ApplicationError> handle(GetChargingStationsQuery query) {
		if (query == null) {
			return Result.failure(ApplicationError.validationError("query", "Query cannot be null"));
		}
		return Result.success(chargingStationRepository.findAll());
	}
}
