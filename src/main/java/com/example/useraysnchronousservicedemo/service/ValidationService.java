package com.example.useraysnchronousservicedemo.service;

import com.example.useraysnchronousservicedemo.context.UserContext;
import com.example.useraysnchronousservicedemo.models.UserRequest;
import com.example.useraysnchronousservicedemo.errors.Error;
import com.example.useraysnchronousservicedemo.validators.DataIntegrityValidator;
import com.example.useraysnchronousservicedemo.validators.RequestValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ValidationService {

    private final List<RequestValidator> requestValidators;
    private final List<DataIntegrityValidator> dataIntegrityValidators;

    /**
     * For each request validator, it runs the validator on each user request.
     * It then concatenates the list of lists of errors that are returned.
     *
     * @param batchRequests Batch of user requests.
     * @return list of errors
     */
    public List<Error> validateBatchRequestErrors(List<UserRequest> batchRequests) {
        return requestValidators.stream()
                .map(
                        validator-> batchRequests.stream().map(validator::validate).filter(Objects::nonNull).toList()
                )
                .flatMap(Collection::stream)
                .toList();
    }

    /**
     * For each data integrity validator, it runs the validator on each user request.
     * It then concatenates the list of lists of errors that are returned.
     *
     * @param context Context containing current existing users as well as useres to be added.
     * @return list of errors
     */
    public List<Error> validateDataIntegrityErrors(UserContext context) {
        return dataIntegrityValidators.stream()
                .map(validator -> validator.validate(context))
                .filter(Objects::nonNull)
                .flatMap(Collection::stream)
                .toList();
    }
}
