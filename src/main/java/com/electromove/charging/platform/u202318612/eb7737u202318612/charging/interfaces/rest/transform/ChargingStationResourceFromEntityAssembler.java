package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingStation;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.resources.ChargingStationResource;

public final class ChargingStationResourceFromEntityAssembler {

    private ChargingStationResourceFromEntityAssembler() {
    }

    public static ChargingStationResource toResource(ChargingStation station) {
        if (station == null) {
            return null;
        }

        return new ChargingStationResource(
                station.getId(),
                station.getStationCode(),
                station.getLocationCode(),
                station.getAvailableEnergy().amount(),
                station.getAvailableEnergy().unit(),
                station.getActiveSessionId()
        );
    }
}

