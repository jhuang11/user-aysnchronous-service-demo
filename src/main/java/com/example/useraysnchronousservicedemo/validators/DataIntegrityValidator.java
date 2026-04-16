package com.example.useraysnchronousservicedemo.validators;

import com.example.useraysnchronousservicedemo.context.UserContext;
import com.example.useraysnchronousservicedemo.dto.UserRequest;
import com.example.useraysnchronousservicedemo.errors.DataIntegrityError;
import com.example.useraysnchronousservicedemo.errors.RequestError;

import java.util.List;

public interface DataIntegrityValidator {
    DataIntegrityError validate(UserContext context);
}
