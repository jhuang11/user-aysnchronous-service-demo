package com.example.useraysnchronousservicedemo.orchestrator;

import com.example.useraysnchronousservicedemo.context.UserContext;
import com.example.useraysnchronousservicedemo.models.UserRequest;
import com.example.useraysnchronousservicedemo.models.RequestStatus;
import com.example.useraysnchronousservicedemo.enums.Status;
import com.example.useraysnchronousservicedemo.service.RequestStatusService;
import com.example.useraysnchronousservicedemo.service.UserService;
import com.example.useraysnchronousservicedemo.service.ValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;


@RequiredArgsConstructor
@Service
public class UserWriteServiceOrchestrator {
    private final UserService userService;
    private final RequestStatusService requestStatusService;
    private final ValidationService validationService;

    @Async
    public void bulkValidateAndWrite(final List<UserRequest> batchUserRequests, final String uuid) {

        // insert a new row in the request status table with the payload
        requestStatusService.insertStatus(uuid, batchUserRequests);
        // update the corresponding row in the request status table that we're validating the data
        requestStatusService.updateStatus(uuid, Status.VALIDATING);

        // check if the batch has any errors (i.e. email is badly formatted)
        final var batchRequestErrors = validationService.validateBatchRequestErrors(batchUserRequests);
        if (!batchRequestErrors.isEmpty()) {
            requestStatusService.updateStatus(uuid, Status.VALIDATION_ERROR);
            return;
        }

        // compare the data to a snapshot of the existing data
        final var existingUsers = userService.getAllUsers();
        final var userContext = new UserContext(existingUsers, batchUserRequests);
        final var dataIntegrityErrors = validationService.validateDataIntegrityErrors(userContext);


        if (!dataIntegrityErrors.isEmpty()) {
            requestStatusService.updateStatusWithErrors(uuid, Status.VALIDATION_ERROR, dataIntegrityErrors);
            return;
        }
        requestStatusService.updateStatus(uuid, Status.WRITING);

        // @todo: handle errors for writing
        userService.bulkWrite(batchUserRequests);
        requestStatusService.updateStatus(uuid, Status.SUCCESS);


    }

    public RequestStatus getRequestStatus(final String uuid) {
        return requestStatusService.getStatus(uuid);
    }
}
