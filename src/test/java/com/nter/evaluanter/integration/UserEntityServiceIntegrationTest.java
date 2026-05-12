package com.nter.evaluanter.integration;

import com.nter.evaluanter.entity.Address;
import com.nter.evaluanter.entity.UserEntity;
import com.nter.evaluanter.exception.UserAlreadyExistsException;
import com.nter.evaluanter.exception.UserNotFoundException;
import com.nter.evaluanter.service.UserEntityService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Integration tests for UserEntityService.
 * Uses the test profile with H2 create-drop database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Tag("integration")
@DisplayName("UserEntityService Integration Tests")
class UserEntityServiceIntegrationTest {

    private static final String TEST_NAME = "Integration User";
    private static final String TEST_EMAIL = "integration@example.com";
    private static final String TEST_STREET = "Integration St";
    private static final String TEST_CITY = "Test City";
    private static final String TEST_STATE = "TS";
    private static final String TEST_ZIP = "00000";

    @Autowired
    private UserEntityService userEntityService;

    /**
     * Tests creating and finding a user through the full stack.
     */
    @Test
    @Order(1)
    @DisplayName("Should create and find user in the database")
    void createAndFindUser_shouldWorkEndToEnd() {
        Address address = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP);
        UserEntity user = new UserEntity(TEST_NAME, TEST_EMAIL, address);

        UserEntity created = userEntityService.createUser(user);

        assertNotNull(created.getId());
        assertEquals(TEST_NAME, created.getName());
        assertEquals(TEST_EMAIL, created.getEmail());

        UserEntity found = userEntityService.findUserById(created.getId());
        assertEquals(created.getId(), found.getId());
        assertEquals(TEST_NAME, found.getName());
    }

    /**
     * Tests that duplicate email throws exception.
     */
    @Test
    @Order(2)
    @DisplayName("Should throw exception when creating user with duplicate email")
    void createUser_withDuplicateEmail_shouldThrowException() {
        String uniqueEmail = "duplicate-test@example.com";
        Address address = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP);
        UserEntity user = new UserEntity(TEST_NAME, uniqueEmail, address);
        userEntityService.createUser(user);

        Address address2 = new Address("Other St", "Other City", "OT", "11111");
        UserEntity duplicateUser = new UserEntity("Other Name", uniqueEmail, address2);

        assertThrows(UserAlreadyExistsException.class, () -> userEntityService.createUser(duplicateUser));
    }

    /**
     * Tests finding all users.
     */
    @Test
    @Order(3)
    @DisplayName("Should find all users in the database")
    void findAllUsers_shouldReturnAllUsers() {
        Address address = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP);
        UserEntity user = new UserEntity("Find All User", "findall@example.com", address);
        userEntityService.createUser(user);

        List<UserEntity> users = userEntityService.findAllUsers();
        assertNotNull(users);
        assertFalse(users.isEmpty());
    }

    /**
     * Tests deleting a user and verifying it's gone.
     */
    @Test
    @Order(4)
    @DisplayName("Should delete user and throw exception when finding deleted user")
    void deleteUser_shouldRemoveFromDatabase() {
        Address address = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP);
        UserEntity user = new UserEntity("Delete User", "delete@example.com", address);
        UserEntity created = userEntityService.createUser(user);

        userEntityService.deleteUserById(created.getId());

        assertThrows(UserNotFoundException.class, () -> userEntityService.findUserById(created.getId()));
    }

    /**
     * Tests finding user by email.
     */
    @Test
    @Order(5)
    @DisplayName("Should find user by email")
    void findUserByEmail_shouldReturnCorrectUser() {
        String email = "byemail@example.com";
        Address address = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP);
        UserEntity user = new UserEntity("Email User", email, address);
        userEntityService.createUser(user);

        UserEntity found = userEntityService.findUserByEmail(email);
        assertEquals(email, found.getEmail());
    }
}
