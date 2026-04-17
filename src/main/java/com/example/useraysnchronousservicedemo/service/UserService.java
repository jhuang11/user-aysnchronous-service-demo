package com.example.useraysnchronousservicedemo.service;

import com.example.useraysnchronousservicedemo.models.UserRequest;
import com.example.useraysnchronousservicedemo.models.User;
import com.example.useraysnchronousservicedemo.enums.Action;
import com.example.useraysnchronousservicedemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    public List<User> getAllUsers() {
        return userRepository.getAllUsers();
    }
    private void insertUsers(final List<User> usersToInsert) {
        userRepository.insertUsers(usersToInsert);
    }

    private void updateUsers(final List<User> usersToUpdate) {
        userRepository.updateUsers(usersToUpdate);
    }
    private void deleteUsers(final List<Integer> usersToDelete) {
        userRepository.deleteUsers(usersToDelete);
    }

    @Transactional(rollbackFor = Exception.class)
    public void bulkWrite(List<UserRequest> batchUserRequests) {
        final var usersToInsert = batchUserRequests.stream()
                .filter(x -> x.getAction().equals(Action.INSERT))
                .map(x -> new User(x.getId(), x.getFirstName(), x.getLastName(), x.getEmail(), x.getDateOfBirth())).toList();
        final var usersToUpdate = batchUserRequests.stream()
                .filter(x -> x.getAction().equals(Action.UPDATE))
                .map(x -> new User(x.getId(), x.getFirstName(), x.getLastName(), x.getEmail(), x.getDateOfBirth())).toList();
        final var usersToDelete = batchUserRequests.stream()
                .filter(x -> x.getAction().equals(Action.DELETE))
                .map(UserRequest::getId).toList();

        this.insertUsers(usersToInsert);
        this.updateUsers(usersToUpdate);
        this.deleteUsers(usersToDelete);
    }
}
