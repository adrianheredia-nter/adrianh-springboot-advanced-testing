package com.nter.evaluanter;

import com.nter.evaluanter.entity.Address;
import com.nter.evaluanter.exception.UserNotFoundException;
import com.nter.evaluanter.repository.AddressRepository;
import com.nter.evaluanter.service.impl.AddressServiceImpl;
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
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for {@link AddressServiceImpl}.
 * Tests all service methods including success and exception scenarios.
 * Uses Mockito for mocking the repository layer.
 */
@ExtendWith(MockitoExtension.class)
@Tag("unit")
@Tag("service")
@DisplayName("AddressServiceImpl Tests")
class AddressServiceImplTest {

    /** Default test address id. */
    private static final Long TEST_ADDRESS_ID = 1L;

    /** Non-existing address id for negative tests. */
    private static final Long NON_EXISTING_ADDRESS_ID = 999L;

    /** Default test street. */
    private static final String TEST_STREET = "456 Oak Avenue";

    /** Default test city. */
    private static final String TEST_CITY = "New York";

    /** Default test state. */
    private static final String TEST_STATE = "NY";

    /** Default test zip code. */
    private static final String TEST_ZIP_CODE = "10001";

    /** Updated test street. */
    private static final String UPDATED_STREET = "789 Pine Street";

    /** Updated test city. */
    private static final String UPDATED_CITY = "Los Angeles";

    /** Updated test state. */
    private static final String UPDATED_STATE = "CA";

    /** Updated test zip code. */
    private static final String UPDATED_ZIP_CODE = "90001";

    @Mock
    private AddressRepository addressRepository;

    @InjectMocks
    private AddressServiceImpl addressService;

    private Address testAddress;

    /**
     * Sets up test fixtures before each test.
     */
    @BeforeEach
    void setUp() {
        testAddress = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP_CODE);
        testAddress.setId(TEST_ADDRESS_ID);
    }

    @Nested
    @DisplayName("Create Address Tests")
    @Tag("create")
    class CreateAddressTests {

        /**
         * Tests successful address creation.
         */
        @Test
        @DisplayName("Should create address successfully")
        void createAddress_shouldReturnCreatedAddress() {
            when(addressRepository.save(any(Address.class))).thenReturn(testAddress);

            Address result = addressService.createAddress(testAddress);

            assertNotNull(result);
            assertEquals(TEST_STREET, result.getStreet());
            assertEquals(TEST_CITY, result.getCity());
            assertEquals(TEST_STATE, result.getState());
            assertEquals(TEST_ZIP_CODE, result.getZipCode());
            verify(addressRepository, times(1)).save(testAddress);
        }
    }

    @Nested
    @DisplayName("Find Address By Id Tests")
    @Tag("find")
    class FindAddressByIdTests {

        /**
         * Tests successful address retrieval by id.
         */
        @Test
        @DisplayName("Should return address when found by id")
        void findAddressById_whenAddressExists_shouldReturnAddress() {
            when(addressRepository.findById(TEST_ADDRESS_ID)).thenReturn(Optional.of(testAddress));

            Address result = addressService.findAddressById(TEST_ADDRESS_ID);

            assertNotNull(result);
            assertEquals(TEST_ADDRESS_ID, result.getId());
            assertEquals(TEST_STREET, result.getStreet());
            verify(addressRepository, times(1)).findById(TEST_ADDRESS_ID);
        }

        /**
         * Tests that UserNotFoundException is thrown when address is not found.
         */
        @Test
        @DisplayName("Should throw UserNotFoundException when address not found by id")
        void findAddressById_whenAddressDoesNotExist_shouldThrowException() {
            when(addressRepository.findById(NON_EXISTING_ADDRESS_ID)).thenReturn(Optional.empty());

            UserNotFoundException exception = assertThrows(
                    UserNotFoundException.class,
                    () -> addressService.findAddressById(NON_EXISTING_ADDRESS_ID)
            );

            assertTrue(exception.getMessage().contains(NON_EXISTING_ADDRESS_ID.toString()));
            verify(addressRepository, times(1)).findById(NON_EXISTING_ADDRESS_ID);
        }
    }

    @Nested
    @DisplayName("Find All Addresses Tests")
    @Tag("find")
    class FindAllAddressesTests {

        /**
         * Tests retrieval of all addresses when addresses exist.
         */
        @Test
        @DisplayName("Should return list of addresses when addresses exist")
        void findAllAddresses_whenAddressesExist_shouldReturnAddressList() {
            Address secondAddress = new Address("789 Elm St", "Chicago", "IL", "60601");
            secondAddress.setId(2L);
            when(addressRepository.findAll()).thenReturn(List.of(testAddress, secondAddress));

            List<Address> result = addressService.findAllAddresses();

            assertNotNull(result);
            assertEquals(2, result.size());
            verify(addressRepository, times(1)).findAll();
        }

        /**
         * Tests retrieval of all addresses when no addresses exist.
         */
        @Test
        @DisplayName("Should return empty list when no addresses exist")
        void findAllAddresses_whenNoAddressesExist_shouldReturnEmptyList() {
            when(addressRepository.findAll()).thenReturn(Collections.emptyList());

            List<Address> result = addressService.findAllAddresses();

            assertNotNull(result);
            assertTrue(result.isEmpty());
            verify(addressRepository, times(1)).findAll();
        }
    }

    @Nested
    @DisplayName("Update Address Tests")
    @Tag("update")
    class UpdateAddressTests {

        /**
         * Tests successful address update.
         */
        @Test
        @DisplayName("Should update address successfully when address exists")
        void updateAddress_whenAddressExists_shouldReturnUpdatedAddress() {
            Address updatedAddress = new Address(UPDATED_STREET, UPDATED_CITY, UPDATED_STATE, UPDATED_ZIP_CODE);
            Address expectedResult = new Address(UPDATED_STREET, UPDATED_CITY, UPDATED_STATE, UPDATED_ZIP_CODE);
            expectedResult.setId(TEST_ADDRESS_ID);

            when(addressRepository.findById(TEST_ADDRESS_ID)).thenReturn(Optional.of(testAddress));
            when(addressRepository.save(any(Address.class))).thenReturn(expectedResult);

            Address result = addressService.updateAddress(TEST_ADDRESS_ID, updatedAddress);

            assertNotNull(result);
            assertEquals(UPDATED_STREET, result.getStreet());
            assertEquals(UPDATED_CITY, result.getCity());
            assertEquals(UPDATED_STATE, result.getState());
            assertEquals(UPDATED_ZIP_CODE, result.getZipCode());
            verify(addressRepository, times(1)).findById(TEST_ADDRESS_ID);
            verify(addressRepository, times(1)).save(any(Address.class));
        }

        /**
         * Tests that UserNotFoundException is thrown when updating non-existing address.
         */
        @Test
        @DisplayName("Should throw UserNotFoundException when address to update does not exist")
        void updateAddress_whenAddressDoesNotExist_shouldThrowException() {
            Address updatedAddress = new Address(UPDATED_STREET, UPDATED_CITY, UPDATED_STATE, UPDATED_ZIP_CODE);
            when(addressRepository.findById(NON_EXISTING_ADDRESS_ID)).thenReturn(Optional.empty());

            UserNotFoundException exception = assertThrows(
                    UserNotFoundException.class,
                    () -> addressService.updateAddress(NON_EXISTING_ADDRESS_ID, updatedAddress)
            );

            assertTrue(exception.getMessage().contains(NON_EXISTING_ADDRESS_ID.toString()));
            verify(addressRepository, times(1)).findById(NON_EXISTING_ADDRESS_ID);
            verify(addressRepository, never()).save(any(Address.class));
        }
    }

    @Nested
    @DisplayName("Delete Address Tests")
    @Tag("delete")
    class DeleteAddressTests {

        /**
         * Tests successful address deletion.
         */
        @Test
        @DisplayName("Should delete address successfully when address exists")
        void deleteAddressById_whenAddressExists_shouldDeleteSuccessfully() {
            when(addressRepository.existsById(TEST_ADDRESS_ID)).thenReturn(true);

            addressService.deleteAddressById(TEST_ADDRESS_ID);

            verify(addressRepository, times(1)).existsById(TEST_ADDRESS_ID);
            verify(addressRepository, times(1)).deleteById(TEST_ADDRESS_ID);
        }

        /**
         * Tests that UserNotFoundException is thrown when deleting non-existing address.
         */
        @Test
        @DisplayName("Should throw UserNotFoundException when address to delete does not exist")
        void deleteAddressById_whenAddressDoesNotExist_shouldThrowException() {
            when(addressRepository.existsById(NON_EXISTING_ADDRESS_ID)).thenReturn(false);

            UserNotFoundException exception = assertThrows(
                    UserNotFoundException.class,
                    () -> addressService.deleteAddressById(NON_EXISTING_ADDRESS_ID)
            );

            assertTrue(exception.getMessage().contains(NON_EXISTING_ADDRESS_ID.toString()));
            verify(addressRepository, times(1)).existsById(NON_EXISTING_ADDRESS_ID);
            verify(addressRepository, never()).deleteById(anyLong());
        }
    }
}
