package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.querieservices;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.queries.GetChargingStationsQuery;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingStation;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.Result;

import java.util.List;

public interface ChargingStationQueryService {
	Result<List<ChargingStation>, ApplicationError> handle(GetChargingStationsQuery query);
}
