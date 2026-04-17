package com.example.useraysnchronousservicedemo.service;

import com.example.useraysnchronousservicedemo.models.UserRequest;
import com.example.useraysnchronousservicedemo.models.RequestStatus;
import com.example.useraysnchronousservicedemo.enums.Status;
import com.example.useraysnchronousservicedemo.errors.Error;
import com.example.useraysnchronousservicedemo.repository.RequestStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * This service deals with inserting and updating Request Statuses.
 * In order for users to track the state of their requests, the information containing that status
 * needs to be stored somewhere. In this case, it's a database
 */

@Service
@RequiredArgsConstructor
public class RequestStatusService {
    private final RequestStatusRepository repository;
    public void updateStatus(final String uuid, final Enum<Status> status) {
        repository.updateRequestStatus(new RequestStatus(uuid, status));
    }

    public void updateStatusWithErrors(final String uuid, final Enum<Status> status, final List<Error> errors) {
        repository.updateRequestStatus(new RequestStatus(uuid, status, errors));
    }
    public void insertStatus(final String uuid, final List<UserRequest> batchUserRequests) {
        repository.insertNewRequestStatus(
                new RequestStatus(uuid, batchUserRequests, Status.CREATED)
        );
    }
    public RequestStatus getStatus(final String uuid) {
        return repository.getRequest(uuid);
    }


}
