package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingSession;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.resources.ChargingSessionResource;

public final class ChargingSessionResourceFromEntityAssembler {

    private ChargingSessionResourceFromEntityAssembler() {
    }

    public static ChargingSessionResource toResource(ChargingSession session) {
        if (session == null) {
            return null;
        }

        return new ChargingSessionResource(
                session.getId(),
                session.getStationId(),
                session.getVehiclePlate(),
                session.getRequestedEnergy().amount(),
                session.getRequestedEnergy().unit(),
                session.getSessionStatus(),
                session.getRequestedAt()
        );
    }
}

