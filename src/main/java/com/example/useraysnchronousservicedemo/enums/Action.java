package com.example.useraysnchronousservicedemo.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Action {
    INSERT("INSERT"), UPDATE("UPDATE"), DELETE("DELETE");

    private final String jsonValue;

    Action(final String json) {
        this.jsonValue = json;
    }

    @JsonValue
    public String jsonValue() {
        return this.jsonValue;
    }
}
