package com.example.useraysnchronousservicedemo.context;

import com.example.useraysnchronousservicedemo.models.UserRequest;
import com.example.useraysnchronousservicedemo.models.User;
import lombok.Getter;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Getter
public class UserContext {

    private final List<User> existingUsers;
    private final List<UserRequest> userRequests;
    private final Map<Integer, User> usersById;
    private final Map<String, User> usersByEmail;
    
    public UserContext(final List<User> existingUsers, List<UserRequest> userRequests) {
        this.existingUsers = existingUsers;
        this.userRequests = userRequests;
        this.usersById = this.existingUsers.stream().collect(Collectors.toMap(User::id, Function.identity()));
        this.usersByEmail = this.existingUsers.stream().collect(Collectors.toMap(User::email, Function.identity()));
    }
}
