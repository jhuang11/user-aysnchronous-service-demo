package com.example.useraysnchronousservicedemo.service;

import com.example.useraysnchronousservicedemo.context.UserContext;
import com.example.useraysnchronousservicedemo.dto.UserDto;
import com.example.useraysnchronousservicedemo.dto.UserRequest;
import com.example.useraysnchronousservicedemo.entity.RequestStatusEntity;
import com.example.useraysnchronousservicedemo.entity.UserEntity;
import com.example.useraysnchronousservicedemo.enums.Action;
import com.example.useraysnchronousservicedemo.enums.Status;
import com.example.useraysnchronousservicedemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RequiredArgsConstructor
@Service
public class UserWriteServiceOrchestrator {
    private final UserService userService;
    private final RequestStatusService requestStatusService;
    private final ValidationService validationService;
    private final UserRepository userRepository;

    @Async
    public CompletableFuture<Void> updateBulkUsers(final List<UserRequest> batchUserRequests, final String uuid) {
        requestStatusService.insertStatus(uuid, batchUserRequests);
        // @todo: validate batch

        final var existingUsers = userService.getAllUsers();
        final var userContext = new UserContext(existingUsers, batchUserRequests);
        // @todo: create validation service
        // @todo: move all below to a separte method
        final var usersToAdd = batchUserRequests.stream()
                .filter(x-> x.getAction().equals(Action.INSERT))
                .map(x -> new UserEntity(x.getId(), x.getFirstName(), x.getLastName(), x.getEmail(), x.getDateOfBirth())).toList();
        final var usersToUpdate = batchUserRequests.stream()
                .filter(x -> x.getAction().equals(Action.UPDATE))
                .map(x -> new UserEntity(x.getId(), x.getFirstName(), x.getLastName(), x.getEmail(), x.getDateOfBirth())).toList();
        final var usersToDelete = batchUserRequests.stream()
                .filter(x -> x.getAction().equals(Action.DELETE))
                .map(UserRequest::getId).toList();

        userRepository.addUsers(usersToAdd);
        userRepository.updateUsers(usersToUpdate);
        userRepository.deleteUsers(usersToDelete);
        return CompletableFuture.allOf();
    }
    public RequestStatusEntity getRequestStatus(final String uuid) {
        return requestStatusService.getStatus(uuid);
    }

}
