package com.example.useraysnchronousservicedemo.controller;

import com.example.useraysnchronousservicedemo.dto.UserRequest;
import com.example.useraysnchronousservicedemo.service.UserWriteServiceOrchestrator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserWriteServiceOrchestrator userService;

    @Operation(
            summary = "This endpoints inserts/updates/deletes data in bulk and returns a uuid for a user to check the status" +
                    "of the transaction in the future"
            )
    @PostMapping("/bulkUpdateUsers")
    public String bulkUpdateUsers(final List<UserRequest> users) {
        final var uuid = UUID.randomUUID().toString();
        userService.updateBulkUsers(users, uuid);
        return uuid;
    }

    @Operation(
            summary = "Gets the status of a transaction by uuid",
            parameters = {
                    @Parameter(
                            in = ParameterIn.QUERY,
                            name = "verbose",
                            schema = @Schema(allowableValues = { "Yes", "No",}),
                            description ="if verbose is selected, a more detailed explanation of the errors will appear")
            })
    @PostMapping("/getStatus")
    public String getStatus(final String uuid, final String verbose) {
        return verbose;
    }
}
