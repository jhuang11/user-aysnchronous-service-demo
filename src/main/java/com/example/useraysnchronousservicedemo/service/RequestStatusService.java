package com.example.useraysnchronousservicedemo.service;

import com.example.useraysnchronousservicedemo.dto.UserRequest;
import com.example.useraysnchronousservicedemo.entity.RequestStatusEntity;
import com.example.useraysnchronousservicedemo.enums.Status;
import com.example.useraysnchronousservicedemo.repository.RequestStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RequestStatusService {
    private final RequestStatusRepository repository;
    public void updateStatus(RequestStatusEntity requestStatus) {
        repository.updateRequestStatus(requestStatus);
    }
    public void insertStatus(final String uuid, final List<UserRequest> batchUserRequests) {
        repository.insertNewRequestStatus(
                new RequestStatusEntity(uuid, batchUserRequests, Status.CREATED)
        );
    }
    public RequestStatusEntity getStatus(final String uuid) {
        return repository.getRequest(uuid);
    }


}
