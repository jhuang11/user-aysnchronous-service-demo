package com.example.useraysnchronousservicedemo.errors;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class InvalidEmailError implements Error {
    private final String email;

    @Override
    public String code() {
        return "INVALID_EMAIL";
    }

    @Override
    public String message() {
        return " The following email is invalid: " + email;
    }
}
