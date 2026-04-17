package com.example.useraysnchronousservicedemo.controller;

import com.example.useraysnchronousservicedemo.models.UserRequest;
import com.example.useraysnchronousservicedemo.models.RequestStatus;
import com.example.useraysnchronousservicedemo.orchestrator.UserWriteServiceOrchestrator;
import io.swagger.v3.oas.annotations.Operation;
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
                    "of the request in the future"
            )
    @PostMapping("/bulkWriteUsers")
    public String bulkWriteUsers(@RequestBody final List<UserRequest> users) {
        final var uuid = UUID.randomUUID().toString();
        // Because the method below is async, the user will not be affected
        // by anything below. The user will get the uuid and will know none the wiser.
        userService.bulkValidateAndWrite(users, uuid);
        return uuid;
    }

    @Operation(summary = "Gets the status of a request by uuid")
    @GetMapping("/getStatus")
    public RequestStatus getStatus(final String uuid) {
        return userService.getRequestStatus(uuid);
    }
}
