package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.controllers;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.queries.GetChargingStationsQuery;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.querieservices.ChargingStationQueryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/charging-stations", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Charging Stations", description = "Operations related to charging stations")
public class ChargingStationController {
	private final ChargingStationQueryService chargingStationQueryService;
	
	public ChargingStationController(ChargingStationQueryService chargingStationQueryService) {
		this.chargingStationQueryService = chargingStationQueryService;
	}
	
	// To get all
	@GetMapping
	@Operation(
			summary = "Get all charging stations",
			description = "Retrieves a list of all available charging stations."
	)
	@ApiResponse(responseCode = "200", description = "Ok, list of charging stations retrieved successfully")
	public ResponseEntity<?> getAllChargingStations() {
		return ResponseEntity.ok(chargingStationQueryService.handle(new GetChargingStationsQuery()));
	}
}
