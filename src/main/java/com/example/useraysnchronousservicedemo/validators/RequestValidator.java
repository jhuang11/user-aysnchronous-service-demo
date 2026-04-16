package com.example.useraysnchronousservicedemo.validators;

import com.example.useraysnchronousservicedemo.dto.UserRequest;
import com.example.useraysnchronousservicedemo.errors.RequestError;

import java.util.List;

public interface RequestValidator {
    RequestError validate(List<UserRequest> userRequests);

}
