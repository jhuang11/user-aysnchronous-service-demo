package com.example.useraysnchronousservicedemo.models;

import jakarta.annotation.Nullable;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record User(@Nullable Integer id, String firstName, String lastName, String email, LocalDate dateOfBirth) {

}
