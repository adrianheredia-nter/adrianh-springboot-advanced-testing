package com.nter.evaluanter.service;

import com.nter.evaluanter.entity.UserEntity;

import java.util.List;

/**
 * Service interface for user entity operations.
 * Defines methods for creating, finding, and deleting users.
 */
public interface UserEntityService {

    /**
     * Creates a new user in the system.
     *
     * @param userEntity the user to create
     * @return the created user with generated id
     * @throws com.nter.evaluanter.exception.UserAlreadyExistsException if a user with the same email already exists
     */
    UserEntity createUser(UserEntity userEntity);

    /**
     * Finds a user by their id.
     *
     * @param id the user id
     * @return the found user
     * @throws com.nter.evaluanter.exception.UserNotFoundException if the user is not found
     */
    UserEntity findUserById(Long id);

    /**
     * Finds a user by their email.
     *
     * @param email the user email
     * @return the found user
     * @throws com.nter.evaluanter.exception.UserNotFoundException if the user is not found
     */
    UserEntity findUserByEmail(String email);

    /**
     * Retrieves all users in the system.
     *
     * @return a list of all users
     */
    List<UserEntity> findAllUsers();

    /**
     * Deletes a user by their id.
     *
     * @param id the user id to delete
     * @throws com.nter.evaluanter.exception.UserNotFoundException if the user is not found
     */
    void deleteUserById(Long id);
}
