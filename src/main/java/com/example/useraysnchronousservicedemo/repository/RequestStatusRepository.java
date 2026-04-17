package com.example.useraysnchronousservicedemo.repository;

import com.example.useraysnchronousservicedemo.enums.Action;
import com.example.useraysnchronousservicedemo.enums.Status;
import com.example.useraysnchronousservicedemo.errors.EmailExistsError;
import com.example.useraysnchronousservicedemo.models.RequestStatus;
import com.example.useraysnchronousservicedemo.models.UserRequest;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * @todo actually set up sql database and implement logic
 */
@Repository
public class RequestStatusRepository {
    public void insertNewRequestStatus(final RequestStatus requestStatus) {}

    public void updateRequestStatus(final RequestStatus requestStatus) {}

    public RequestStatus getRequest(final String uuid) {
        // We are returning a dummy RequestStatus for the controller endpoint for demonstration purposes.
        return RequestStatus.builder()
                .status(Status.VALIDATION_ERROR)
                .dateCreated(LocalDate.now())
                .dateUpdated(LocalDate.now())
                .userRequests(
                        List.of(
                                UserRequest.builder()
                                        .email("han_solo@holo.net")
                                        .firstName("Han")
                                        .lastName("Solo")
                                        .action(Action.INSERT)
                                        .build()
                        )
                )
                .errors(List.of(new EmailExistsError("han_solo@holo.net")))
                .uuid(uuid).build();
    }
}
