package com.example.useraysnchronousservicedemo.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Status {
    CREATED("CREATED"),
    VALIDATING("VALIDATING"),
    WRITING("WRITING"),
    VALIDATION_ERROR("VALIDATION_ERROR"),
    WRITING_ERROR("WRITING_ERROR"),
    SUCCESS("SUCCESS"),
    UNKNOWN_ERROR("UNKNOWN_ERROR");

    private final String jsonValue;

    Status(final String json) {
        this.jsonValue = json;
    }

    @JsonValue
    public String jsonValue() {
        return this.jsonValue;
    }
}
