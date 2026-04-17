package com.example.useraysnchronousservicedemo.validators;

import com.example.useraysnchronousservicedemo.models.UserRequest;
import com.example.useraysnchronousservicedemo.enums.Action;
import com.example.useraysnchronousservicedemo.errors.Error;
import com.example.useraysnchronousservicedemo.errors.InvalidEmailError;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class InvalidEmailValidator implements RequestValidator {

    private static final String EMAIL_PATTERN = "^(.+)@(\\S+) $"
            ;
    @Override
    public Error validate(UserRequest userRequest) {
        if (userRequest.getAction() != Action.DELETE) {
            final var isValidEmail = Pattern.compile(EMAIL_PATTERN)
                    .matcher(userRequest.getEmail())
                    .matches();
            if (!isValidEmail) {
                return new InvalidEmailError(userRequest.getEmail());
            }
        }
        return null;

    }
}
