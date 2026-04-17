package com.example.useraysnchronousservicedemo.models;

import com.example.useraysnchronousservicedemo.enums.Action;
import jakarta.annotation.Nullable;
import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@Builder
public class UserRequest {

    private Action action;
    // Depending on certain actions, some fields won't be filled out.
    // For example, we won't enter the id for the insert action,
    // but we will fill that field out for updates and deletes.
    // In MVP, we will have the fields be validated based on their actions
    @Nullable
    private Integer id;
    @Nullable
    private String firstName;
    @Nullable
    private String lastName;
    @Nullable
    private String email;
    @Nullable
    private LocalDate dateOfBirth;
}
