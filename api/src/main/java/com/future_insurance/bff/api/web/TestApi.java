package com.future_insurance.bff.api.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;

@Tag(name = "Test API", description = "API for testing purposes")
public interface TestApi {

    @Operation(summary = "Health Check", description = "Returns the health status of the application")
    @PostMapping("/health")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Application is healthy")})
    void healthCheck();

}
