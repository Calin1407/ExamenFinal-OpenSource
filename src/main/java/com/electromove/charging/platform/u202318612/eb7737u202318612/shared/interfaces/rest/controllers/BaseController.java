package com.electromove.charging.platform.u202318612.eb7737u202318612.shared.interfaces.rest.controllers;

import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.application.result.Result;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.interfaces.rest.resources.MessageResource;
import com.electromove.charging.platform.u202318612.eb7737u202318612.shared.interfaces.rest.transform.ProblemDetailFromApplicationErrorAssembler;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.function.Function;

public class BaseController {
	public static <T> ResponseEntity<?> toResponse(
			Result<T, ApplicationError> result,
			Function<T, ?> resourceAssembler,
			HttpStatusCode successStatus
	) {
		return switch (result) {
			case Result.Success<T, ApplicationError> success ->
					ResponseEntity.status(successStatus).body(resourceAssembler.apply(success.value()));
			case Result.Failure<T, ApplicationError> failure -> toErrorResponse(failure.error());
		};
	}
	
	public static ResponseEntity<MessageResource> toErrorResponse(ApplicationError error) {
		var problemDetail = ProblemDetailFromApplicationErrorAssembler
				                    .toProblemDetailFromApplicationError(error);
		return ResponseEntity.status(problemDetail.getStatus())
				       .body(new MessageResource(problemDetail.getDetail()));
	}
}
