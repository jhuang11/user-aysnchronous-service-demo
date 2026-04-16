package com.example.useraysnchronousservicedemo.service;

import com.example.useraysnchronousservicedemo.context.UserContext;
import com.example.useraysnchronousservicedemo.dto.UserRequest;
import com.example.useraysnchronousservicedemo.entity.UserEntity;
import com.example.useraysnchronousservicedemo.errors.DataIntegrityError;
import com.example.useraysnchronousservicedemo.errors.RequestError;
import com.example.useraysnchronousservicedemo.errors.ValidationError;
import com.example.useraysnchronousservicedemo.repository.UserRepository;
import com.example.useraysnchronousservicedemo.validators.DataIntegrityValidator;
import com.example.useraysnchronousservicedemo.validators.RequestValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ValidationService {
    private final List<RequestValidator> requestValidators;
    private final List<DataIntegrityValidator> dataIntegrityValidators;
    public List<RequestError> validateBatchRequestErrors(List<UserRequest> userRequests) {
        return requestValidators.stream()
                .map(validator -> validator.validate(userRequests))
                .filter(Objects::nonNull)
                .toList();
    }

    public List<DataIntegrityError> validateDataIntegrityErrors(UserContext context) {
        return dataIntegrityValidators.stream()
                .map(validator -> validator.validate(context))
                .filter(Objects::nonNull)
                .toList();
    }
}
