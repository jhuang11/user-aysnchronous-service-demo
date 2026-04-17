package com.example.useraysnchronousservicedemo.errors;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EmailExistsError implements Error {

    private final String email;

    @Override
    public String code() {
        return "EMAIL_ALREADY_EXISTS";
    }

    @Override
    public String message() {
        return "The email: " + email + " already exists.";
    }
}
