package com.example.useraysnchronousservicedemo.repository;

import com.example.useraysnchronousservicedemo.models.User;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @todo actually set up sql database and implement logic
 */
@Repository
public class UserRepository {

    public void insertUsers(List<User> newUsers) {}

    public List<User> getAllUsers() {
        return List.of();
    }

    public void updateUsers(List<User> updatedUsers) {}

    public void deleteUsers(List<Integer> userIds) {}

}
