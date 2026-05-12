package com.nter.evaluanter;

import com.nter.evaluanter.entity.Address;
import com.nter.evaluanter.entity.UserEntity;
import com.nter.evaluanter.exception.UserAlreadyExistsException;
import com.nter.evaluanter.exception.UserNotFoundException;
import com.nter.evaluanter.repository.UserEntityRepository;
import com.nter.evaluanter.service.impl.UserEntityServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for {@link UserEntityServiceImpl}.
 * Tests all service methods including success and exception scenarios.
 * Uses Mockito for mocking the repository layer.
 */
@ExtendWith(MockitoExtension.class)
@Tag("unit")
@Tag("service")
@DisplayName("UserEntityServiceImpl Tests")
class UserEntityServiceImplTest {

    /** Default test user name. */
    private static final String TEST_USER_NAME = "John Doe";

    /** Default test user email. */
    private static final String TEST_USER_EMAIL = "john.doe@example.com";

    /** Default test user id. */
    private static final Long TEST_USER_ID = 1L;

    /** Non-existing user id for negative tests. */
    private static final Long NON_EXISTING_USER_ID = 999L;

    /** Default test street. */
    private static final String TEST_STREET = "123 Main St";

    /** Default test city. */
    private static final String TEST_CITY = "Springfield";

    /** Default test state. */
    private static final String TEST_STATE = "IL";

    /** Default test zip code. */
    private static final String TEST_ZIP_CODE = "62701";

    @Mock
    private UserEntityRepository userEntityRepository;

    @InjectMocks
    private UserEntityServiceImpl userEntityService;

    private UserEntity testUser;
    private Address testAddress;

    /**
     * Sets up test fixtures before each test.
     */
    @BeforeEach
    void setUp() {
        testAddress = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP_CODE);
        testAddress.setId(TEST_USER_ID);
        testUser = new UserEntity(TEST_USER_NAME, TEST_USER_EMAIL, testAddress);
        testUser.setId(TEST_USER_ID);
    }

    @Nested
    @DisplayName("Create User Tests")
    @Tag("create")
    class CreateUserTests {

        /**
         * Tests successful user creation when email does not exist.
         */
        @Test
        @DisplayName("Should create user successfully when email does not exist")
        void createUser_whenEmailDoesNotExist_shouldReturnCreatedUser() {
            when(userEntityRepository.existsByEmail(TEST_USER_EMAIL)).thenReturn(false);
            when(userEntityRepository.save(any(UserEntity.class))).thenReturn(testUser);

            UserEntity result = userEntityService.createUser(testUser);

            assertNotNull(result);
            assertEquals(TEST_USER_NAME, result.getName());
            assertEquals(TEST_USER_EMAIL, result.getEmail());
            assertEquals(testAddress, result.getAddress());
            verify(userEntityRepository, times(1)).existsByEmail(TEST_USER_EMAIL);
            verify(userEntityRepository, times(1)).save(testUser);
        }

        /**
         * Tests that UserAlreadyExistsException is thrown when email already exists.
         */
        @Test
        @DisplayName("Should throw UserAlreadyExistsException when email already exists")
        void createUser_whenEmailAlreadyExists_shouldThrowException() {
            when(userEntityRepository.existsByEmail(TEST_USER_EMAIL)).thenReturn(true);

            UserAlreadyExistsException exception = assertThrows(
                    UserAlreadyExistsException.class,
                    () -> userEntityService.createUser(testUser)
            );

            assertTrue(exception.getMessage().contains(TEST_USER_EMAIL));
            verify(userEntityRepository, times(1)).existsByEmail(TEST_USER_EMAIL);
            verify(userEntityRepository, never()).save(any(UserEntity.class));
        }
    }

    @Nested
    @DisplayName("Find User By Id Tests")
    @Tag("find")
    class FindUserByIdTests {

        /**
         * Tests successful user retrieval by id.
         */
        @Test
        @DisplayName("Should return user when found by id")
        void findUserById_whenUserExists_shouldReturnUser() {
            when(userEntityRepository.findById(TEST_USER_ID)).thenReturn(Optional.of(testUser));

            UserEntity result = userEntityService.findUserById(TEST_USER_ID);

            assertNotNull(result);
            assertEquals(TEST_USER_ID, result.getId());
            assertEquals(TEST_USER_NAME, result.getName());
            verify(userEntityRepository, times(1)).findById(TEST_USER_ID);
        }

        /**
         * Tests that UserNotFoundException is thrown when user is not found by id.
         */
        @Test
        @DisplayName("Should throw UserNotFoundException when user not found by id")
        void findUserById_whenUserDoesNotExist_shouldThrowException() {
            when(userEntityRepository.findById(NON_EXISTING_USER_ID)).thenReturn(Optional.empty());

            UserNotFoundException exception = assertThrows(
                    UserNotFoundException.class,
                    () -> userEntityService.findUserById(NON_EXISTING_USER_ID)
            );

            assertTrue(exception.getMessage().contains(NON_EXISTING_USER_ID.toString()));
            verify(userEntityRepository, times(1)).findById(NON_EXISTING_USER_ID);
        }
    }

    @Nested
    @DisplayName("Find User By Email Tests")
    @Tag("find")
    class FindUserByEmailTests {

        /**
         * Tests successful user retrieval by email.
         */
        @Test
        @DisplayName("Should return user when found by email")
        void findUserByEmail_whenUserExists_shouldReturnUser() {
            when(userEntityRepository.findByEmail(TEST_USER_EMAIL)).thenReturn(Optional.of(testUser));

            UserEntity result = userEntityService.findUserByEmail(TEST_USER_EMAIL);

            assertNotNull(result);
            assertEquals(TEST_USER_EMAIL, result.getEmail());
            verify(userEntityRepository, times(1)).findByEmail(TEST_USER_EMAIL);
        }

        /**
         * Tests that UserNotFoundException is thrown when user is not found by email.
         */
        @Test
        @DisplayName("Should throw UserNotFoundException when user not found by email")
        void findUserByEmail_whenUserDoesNotExist_shouldThrowException() {
            when(userEntityRepository.findByEmail(anyString())).thenReturn(Optional.empty());

            UserNotFoundException exception = assertThrows(
                    UserNotFoundException.class,
                    () -> userEntityService.findUserByEmail("nonexistent@example.com")
            );

            assertNotNull(exception.getMessage());
            verify(userEntityRepository, times(1)).findByEmail("nonexistent@example.com");
        }
    }

    @Nested
    @DisplayName("Find All Users Tests")
    @Tag("find")
    class FindAllUsersTests {

        /**
         * Tests retrieval of all users when users exist.
         */
        @Test
        @DisplayName("Should return list of users when users exist")
        void findAllUsers_whenUsersExist_shouldReturnUserList() {
            UserEntity secondUser = new UserEntity("Jane Doe", "jane@example.com", testAddress);
            secondUser.setId(2L);
            when(userEntityRepository.findAll()).thenReturn(List.of(testUser, secondUser));

            List<UserEntity> result = userEntityService.findAllUsers();

            assertNotNull(result);
            assertEquals(2, result.size());
            verify(userEntityRepository, times(1)).findAll();
        }

        /**
         * Tests retrieval of all users when no users exist.
         */
        @Test
        @DisplayName("Should return empty list when no users exist")
        void findAllUsers_whenNoUsersExist_shouldReturnEmptyList() {
            when(userEntityRepository.findAll()).thenReturn(Collections.emptyList());

            List<UserEntity> result = userEntityService.findAllUsers();

            assertNotNull(result);
            assertTrue(result.isEmpty());
            verify(userEntityRepository, times(1)).findAll();
        }
    }

    @Nested
    @DisplayName("Delete User Tests")
    @Tag("delete")
    class DeleteUserTests {

        /**
         * Tests successful user deletion by id.
         */
        @Test
        @DisplayName("Should delete user successfully when user exists")
        void deleteUserById_whenUserExists_shouldDeleteSuccessfully() {
            when(userEntityRepository.existsById(TEST_USER_ID)).thenReturn(true);

            userEntityService.deleteUserById(TEST_USER_ID);

            verify(userEntityRepository, times(1)).existsById(TEST_USER_ID);
            verify(userEntityRepository, times(1)).deleteById(TEST_USER_ID);
        }

        /**
         * Tests that UserNotFoundException is thrown when trying to delete non-existing user.
         */
        @Test
        @DisplayName("Should throw UserNotFoundException when user to delete does not exist")
        void deleteUserById_whenUserDoesNotExist_shouldThrowException() {
            when(userEntityRepository.existsById(NON_EXISTING_USER_ID)).thenReturn(false);

            UserNotFoundException exception = assertThrows(
                    UserNotFoundException.class,
                    () -> userEntityService.deleteUserById(NON_EXISTING_USER_ID)
            );

            assertTrue(exception.getMessage().contains(NON_EXISTING_USER_ID.toString()));
            verify(userEntityRepository, times(1)).existsById(NON_EXISTING_USER_ID);
            verify(userEntityRepository, never()).deleteById(anyLong());
        }
    }
}
