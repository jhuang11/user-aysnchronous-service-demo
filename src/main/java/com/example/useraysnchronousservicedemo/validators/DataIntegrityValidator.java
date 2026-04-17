package com.example.useraysnchronousservicedemo.validators;

import com.example.useraysnchronousservicedemo.context.UserContext;
import com.example.useraysnchronousservicedemo.errors.Error;

import java.util.List;

/**
 * These validators generally deal with validations that would break the database.
 * This does not mean we rely solely on these validations as we also need database constraints
 * to be set up. It simply means we can do it in-application and return the errors in a more user-friendly way.
 */
public interface DataIntegrityValidator {
    List<Error> validate(UserContext context);
}
