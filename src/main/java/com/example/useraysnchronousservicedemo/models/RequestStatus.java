package com.example.useraysnchronousservicedemo.models;

import com.example.useraysnchronousservicedemo.enums.Status;
import com.example.useraysnchronousservicedemo.errors.Error;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class RequestStatus {
    public final String uuid;
    public final List<UserRequest> userRequests;
    public final Enum<Status> status;
    private final List<Error> errors;
    public final LocalDate dateCreated;
    public final LocalDate dateUpdated;

    public RequestStatus(final String uuid, final List<UserRequest> userRequests, final Enum<Status> status) {
        this.uuid = uuid;
        this.userRequests = userRequests;
        this.status = status;
        errors = null;
        dateCreated = null;
        dateUpdated = null;
    }

    public RequestStatus(final String uuid, final Enum<Status> status) {
        this.uuid = uuid;
        this.userRequests = null;
        this.status = status;
        errors = null;
        dateCreated = null;
        dateUpdated = null;
    }

    public RequestStatus(final String uuid, final Enum<Status> status, final List<Error> errors) {
        this.uuid = uuid;
        this.userRequests = null;
        this.status = status;
        this.errors = errors;
        dateCreated = null;
        dateUpdated = null;
    }
}
