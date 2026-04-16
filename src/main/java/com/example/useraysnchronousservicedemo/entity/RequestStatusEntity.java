package com.example.useraysnchronousservicedemo.entity;

import com.example.useraysnchronousservicedemo.dto.UserRequest;
import com.example.useraysnchronousservicedemo.enums.Status;
import com.example.useraysnchronousservicedemo.errors.ValidationError;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class RequestStatusEntity {
    public final String uuid;
    public final List<UserRequest> userRequests;
    public final Enum<Status> status;
    private final List<Error> errors;
    public final LocalDate dateCreated;
    public final LocalDate dateUpdated;

    public RequestStatusEntity(final String uuid, final List<UserRequest> userRequests, final Enum<Status> status) {
        this.uuid = uuid;
        this.userRequests = userRequests;
        this.status = status;
        errors = null;
        dateCreated = null;
        dateUpdated = null;
    }
}
