package com.nter.evaluanter.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit tests for the {@link Address} class.
 * Tests constructors, getters, setters, and toString method.
 */
@Tag("unit")
@Tag("entity")
@DisplayName("Address Tests")
class AddressTest {

    private static final String TEST_STREET = "123 Main St";
    private static final String TEST_CITY = "Springfield";
    private static final String TEST_STATE = "IL";
    private static final String TEST_ZIP_CODE = "62701";
    private static final Long TEST_ID = 1L;

    /**
     * Tests the default no-args constructor.
     */
    @Test
    @DisplayName("Should create empty address with default constructor")
    void defaultConstructor_shouldCreateEmptyAddress() {
        Address address = new Address();

        assertNull(address.getId());
        assertNull(address.getStreet());
        assertNull(address.getCity());
        assertNull(address.getState());
        assertNull(address.getZipCode());
    }

    /**
     * Tests the parameterized constructor.
     */
    @Test
    @DisplayName("Should create address with parameterized constructor")
    void parameterizedConstructor_shouldCreateAddressWithValues() {
        Address address = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP_CODE);

        assertEquals(TEST_STREET, address.getStreet());
        assertEquals(TEST_CITY, address.getCity());
        assertEquals(TEST_STATE, address.getState());
        assertEquals(TEST_ZIP_CODE, address.getZipCode());
    }

    /**
     * Tests all setter and getter methods.
     */
    @Test
    @DisplayName("Should set and get all fields correctly")
    void settersAndGetters_shouldWorkCorrectly() {
        Address address = new Address();

        address.setId(TEST_ID);
        address.setStreet(TEST_STREET);
        address.setCity(TEST_CITY);
        address.setState(TEST_STATE);
        address.setZipCode(TEST_ZIP_CODE);

        assertEquals(TEST_ID, address.getId());
        assertEquals(TEST_STREET, address.getStreet());
        assertEquals(TEST_CITY, address.getCity());
        assertEquals(TEST_STATE, address.getState());
        assertEquals(TEST_ZIP_CODE, address.getZipCode());
    }

    /**
     * Tests the toString method.
     */
    @Test
    @DisplayName("Should return correct string representation")
    void toString_shouldReturnCorrectString() {
        Address address = new Address(TEST_STREET, TEST_CITY, TEST_STATE, TEST_ZIP_CODE);
        address.setId(TEST_ID);

        String result = address.toString();

        assertNotNull(result);
        assertEquals("Address{id=1, street='123 Main St', city='Springfield', state='IL', zipCode='62701'}", result);
    }
}
