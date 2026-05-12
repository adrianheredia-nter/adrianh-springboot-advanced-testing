package com.nter.evaluanter.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit tests for the {@link UserAlreadyExistsException} class.
 * Tests all constructors and exception behavior.
 */
@Tag("unit")
@Tag("exception")
@DisplayName("UserAlreadyExistsException Tests")
class UserAlreadyExistsExceptionTest {

    private static final String TEST_MESSAGE = "User already exists";

    /**
     * Tests the constructor with message only.
     */
    @Test
    @DisplayName("Should create exception with message")
    void constructor_withMessage_shouldSetMessage() {
        UserAlreadyExistsException exception = new UserAlreadyExistsException(TEST_MESSAGE);

        assertEquals(TEST_MESSAGE, exception.getMessage());
        assertNull(exception.getCause());
    }

    /**
     * Tests the constructor with message and cause.
     */
    @Test
    @DisplayName("Should create exception with message and cause")
    void constructor_withMessageAndCause_shouldSetBoth() {
        RuntimeException cause = new RuntimeException("Original error");
        UserAlreadyExistsException exception = new UserAlreadyExistsException(TEST_MESSAGE, cause);

        assertEquals(TEST_MESSAGE, exception.getMessage());
        assertNotNull(exception.getCause());
        assertEquals(cause, exception.getCause());
    }

    /**
     * Tests that the exception is a RuntimeException.
     */
    @Test
    @DisplayName("Should be instance of RuntimeException")
    void exception_shouldBeRuntimeException() {
        UserAlreadyExistsException exception = new UserAlreadyExistsException(TEST_MESSAGE);

        assertNotNull(exception);
        assertEquals(RuntimeException.class, exception.getClass().getSuperclass());
    }
}
