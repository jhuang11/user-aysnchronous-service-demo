package com.example.useraysnchronousservicedemo.validators;

import com.example.useraysnchronousservicedemo.context.UserContext;
import com.example.useraysnchronousservicedemo.errors.Error;
import com.example.useraysnchronousservicedemo.errors.EmailExistsError;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
public class EmailExistsValidator implements DataIntegrityValidator {
    @Override
    public List<Error> validate(UserContext context) {
        final var existingUsersByEmails = context.getUsersByEmail();
        return context.getUserRequests().stream()
                .map(request -> existingUsersByEmails.containsKey(request.getEmail())
                        ? (Error) new EmailExistsError(request.getEmail())
                        : null)
                .filter(Objects::nonNull)
                .toList();
    }
}
