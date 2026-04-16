package com.example.useraysnchronousservicedemo.entity;

import jakarta.annotation.Nullable;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record UserEntity(@Nullable Integer id, String firstName, String lastName, String email, LocalDate dateOfBirth) {

}
