package com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.controllers;

import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202318612.eb7737u202318612.charging.interfaces.rest.transform.CreateChargingSessionCommandFromResourceAssembler;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.ApplicationError;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.electromove.charging.platform.u202318612.eb7737u202318612.shared.interfaces.rest.controllers.BaseController.toErrorResponse;
import static com.electromove.charging.platform.u202318612.eb7737u202318612.shared.interfaces.rest.controllers.BaseController.toResponse;

@RestController
@RequestMapping(value = "/api/v1/charging-sessions", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Charging Sessions", description = "Operations related to charging sessions")
public class ChargingSessionController {
	private final ChargingSessionCommandService chargingSessionCommandService;
	
	public ChargingSessionController(ChargingSessionCommandService chargingSessionCommandService) {
		this.chargingSessionCommandService = chargingSessionCommandService;
	}
	
	// To implement a new charging session
	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
	@Operation(
			summary = "Create a new charging session",
			description = "Creates a new charging session for a vehicle at a specified charging station."
	)
	@ApiResponses({
				@ApiResponse(responseCode = "201", description = "Charging session created successfully"),
				@ApiResponse(responseCode = "400", description = "Invalid request data"),
				@ApiResponse(responseCode = "404", description = "Charging station not found"),
				@ApiResponse(responseCode = "500", description = "Internal server error")
	})
	public ResponseEntity<?> createChargingSession(@RequestBody CreateChargingSessionResource resource) {
		if (resource == null) {
			return toErrorResponse(ApplicationError.validationError(
					"request-body",
					"Request body is required and cannot be null."
			));
		}
		var command = CreateChargingSessionCommandFromResourceAssembler.toCommand(resource);
		return toResponse(
				chargingSessionCommandService.handle(command),
				CreateChargingSessionCommandFromResourceAssembler::toResource,
				HttpStatusCode.valueOf(201)
		);
	}
	
	
}
