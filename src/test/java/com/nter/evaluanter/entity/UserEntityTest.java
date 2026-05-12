package com.nter.evaluanter.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit tests for the {@link UserEntity} class.
 * Tests constructors, getters, setters, and toString method.
 */
@Tag("unit")
@Tag("entity")
@DisplayName("UserEntity Tests")
class UserEntityTest {

    private static final String TEST_NAME = "John Doe";
    private static final String TEST_EMAIL = "john@example.com";
    private static final Long TEST_ID = 1L;

    /**
     * Tests the default no-args constructor.
     */
    @Test
    @DisplayName("Should create empty user with default constructor")
    void defaultConstructor_shouldCreateEmptyUser() {
        UserEntity user = new UserEntity();

        assertNull(user.getId());
        assertNull(user.getName());
        assertNull(user.getEmail());
        assertNull(user.getAddress());
    }

    /**
     * Tests the parameterized constructor.
     */
    @Test
    @DisplayName("Should create user with parameterized constructor")
    void parameterizedConstructor_shouldCreateUserWithValues() {
        Address address = new Address("Street", "City", "State", "Zip");
        UserEntity user = new UserEntity(TEST_NAME, TEST_EMAIL, address);

        assertEquals(TEST_NAME, user.getName());
        assertEquals(TEST_EMAIL, user.getEmail());
        assertEquals(address, user.getAddress());
    }

    /**
     * Tests all setter and getter methods.
     */
    @Test
    @DisplayName("Should set and get all fields correctly")
    void settersAndGetters_shouldWorkCorrectly() {
        UserEntity user = new UserEntity();
        Address address = new Address("Street", "City", "State", "Zip");

        user.setId(TEST_ID);
        user.setName(TEST_NAME);
        user.setEmail(TEST_EMAIL);
        user.setAddress(address);

        assertEquals(TEST_ID, user.getId());
        assertEquals(TEST_NAME, user.getName());
        assertEquals(TEST_EMAIL, user.getEmail());
        assertEquals(address, user.getAddress());
    }

    /**
     * Tests the toString method.
     */
    @Test
    @DisplayName("Should return correct string representation")
    void toString_shouldReturnCorrectString() {
        UserEntity user = new UserEntity(TEST_NAME, TEST_EMAIL, null);
        user.setId(TEST_ID);

        String result = user.toString();

        assertNotNull(result);
        assertEquals("UserEntity{id=1, name='John Doe', email='john@example.com', address=null}", result);
    }
}
