package com.nter.evaluanter.integration;

import com.nter.evaluanter.entity.Address;
import com.nter.evaluanter.exception.UserNotFoundException;
import com.nter.evaluanter.service.AddressService;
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
 * Integration tests for AddressService.
 * Uses the test profile with H2 create-drop database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Tag("integration")
@DisplayName("AddressService Integration Tests")
class AddressServiceIntegrationTest {

    private static final String TEST_STREET = "Integration Street";
    private static final String TEST_CITY = "Integration City";
    private static final String TEST_STATE = "IC";
    private static final String TEST_ZIP = "12345";

    @Autowired
    private AddressService addressService;

    /**
     * Tests creating and finding an address through the full stack.
     */
    @Test
    @Order(1)
    @DisplayName("Should create and find address in the database")
    void createAndFindAddress_shouldWorkEndToEnd() {
        Address address = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP);

        Address created = addressService.createAddress(address);

        assertNotNull(created.getId());
        assertEquals(TEST_STREET, created.getStreet());
        assertEquals(TEST_CITY, created.getCity());

        Address found = addressService.findAddressById(created.getId());
        assertEquals(created.getId(), found.getId());
    }

    /**
     * Tests finding all addresses.
     */
    @Test
    @Order(2)
    @DisplayName("Should find all addresses in the database")
    void findAllAddresses_shouldReturnAllAddresses() {
        Address address = new Address("Find All St", "Find City", "FC", "99999");
        addressService.createAddress(address);

        List<Address> addresses = addressService.findAllAddresses();
        assertNotNull(addresses);
        assertFalse(addresses.isEmpty());
    }

    /**
     * Tests updating an existing address.
     */
    @Test
    @Order(3)
    @DisplayName("Should update address in the database")
    void updateAddress_shouldModifyExistingAddress() {
        Address address = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP);
        Address created = addressService.createAddress(address);

        Address updateData = new Address("Updated St", "Updated City", "UC", "54321");
        Address updated = addressService.updateAddress(created.getId(), updateData);

        assertEquals("Updated St", updated.getStreet());
        assertEquals("Updated City", updated.getCity());
    }

    /**
     * Tests deleting an address and verifying it's gone.
     */
    @Test
    @Order(4)
    @DisplayName("Should delete address and throw exception when finding deleted address")
    void deleteAddress_shouldRemoveFromDatabase() {
        Address address = new Address("Delete St", "Delete City", "DC", "00000");
        Address created = addressService.createAddress(address);

        addressService.deleteAddressById(created.getId());

        assertThrows(UserNotFoundException.class, () -> addressService.findAddressById(created.getId()));
    }

    /**
     * Tests that finding non-existing address throws exception.
     */
    @Test
    @Order(5)
    @DisplayName("Should throw exception when address not found")
    void findAddressById_whenNotExists_shouldThrowException() {
        assertThrows(UserNotFoundException.class, () -> addressService.findAddressById(9999L));
    }
}
