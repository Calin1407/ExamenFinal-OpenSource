package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.aggregate.ChargingSession;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.resources.CreateChargingSessionResource;

public final class CreateChargingSessionCommandFromResourceAssembler {

    private CreateChargingSessionCommandFromResourceAssembler() {
    }

    public static CreateChargingSessionCommand toCommand(CreateChargingSessionResource resource) {
        if (resource == null) {
            return null;
        }

        return new CreateChargingSessionCommand(
                resource.stationId(),
                resource.vehiclePlate(),
                resource.requestedEnergyAmount(),
                resource.requestedEnergyUnit()
        );
    }
    
    public static ChargingSession toResource(ChargingSession entity){
        return new ChargingSession(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate(),
                entity.getRequestedEnergy(),
                entity.getSessionStatus(),
                entity.getRequestedAt()
        );
    }
}

