package com.example.useraysnchronousservicedemo.validators;

import com.example.useraysnchronousservicedemo.models.UserRequest;
import com.example.useraysnchronousservicedemo.errors.Error;

/**
 * These validators generally deal with validations that with the state of the current user request.
 * For example, invalid fields or a badly formatted email would fall under this.
 */
public interface RequestValidator {
    Error validate(UserRequest userRequest);
}
