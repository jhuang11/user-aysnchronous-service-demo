package com.example.useraysnchronousservicedemo.repository;

import com.example.useraysnchronousservicedemo.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserRepository {

    public void addUsers(List<UserEntity> newUsers) {}

    public List<UserEntity> getAllUsers() {
        return List.of();
    }

    public void updateUsers(List<UserEntity> updatedUsers) {}

    public void deleteUsers(List<Integer> userIds) {}

}
