package com.example.useraysnchronousservicedemo.dto;

import com.example.useraysnchronousservicedemo.enums.Action;
import jakarta.annotation.Nullable;
import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@Builder
public class UserRequest {

    private Enum<Action> action;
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
