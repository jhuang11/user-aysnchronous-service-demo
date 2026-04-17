package com.example.useraysnchronousservicedemo.models;

import com.example.useraysnchronousservicedemo.enums.Status;
import com.example.useraysnchronousservicedemo.errors.Error;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class RequestStatus {
    public final String uuid;
    public final List<UserRequest> userRequests;
    public final Status status;
    private final List<Error> errors;
    public final LocalDate dateCreated;
    public final LocalDate dateUpdated;

    public RequestStatus(final String uuid, final List<UserRequest> userRequests, final Status status) {
        this.uuid = uuid;
        this.userRequests = userRequests;
        this.status = status;
        errors = null;
        dateCreated = null;
        dateUpdated = null;
    }

    public RequestStatus(final String uuid, final Status status) {
        this.uuid = uuid;
        this.userRequests = null;
        this.status = status;
        errors = null;
        dateCreated = null;
        dateUpdated = null;
    }

    public RequestStatus(final String uuid, final Status status, final List<Error> errors) {
        this.uuid = uuid;
        this.userRequests = null;
        this.status = status;
        this.errors = errors;
        dateCreated = null;
        dateUpdated = null;
    }

    public RequestStatus(String uuid, List<UserRequest> userRequests, Status status, List<Error> errors, LocalDate dateCreated, LocalDate dateUpdated) {
        this.uuid = uuid;
        this.userRequests = userRequests;
        this.status = status;
        this.errors = errors;
        this.dateCreated = dateCreated;
        this.dateUpdated = dateUpdated;
    }
}
