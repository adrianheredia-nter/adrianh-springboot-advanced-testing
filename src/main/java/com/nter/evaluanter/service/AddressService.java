package com.nter.evaluanter.service;

import com.nter.evaluanter.entity.Address;

import java.util.List;

/**
 * Service interface for address operations.
 * Defines methods for creating, finding, updating, and deleting addresses.
 */
public interface AddressService {

    /**
     * Creates a new address in the system.
     *
     * @param address the address to create
     * @return the created address with generated id
     */
    Address createAddress(Address address);

    /**
     * Finds an address by its id.
     *
     * @param id the address id
     * @return the found address
     * @throws com.nter.evaluanter.exception.UserNotFoundException if the address is not found
     */
    Address findAddressById(Long id);

    /**
     * Retrieves all addresses in the system.
     *
     * @return a list of all addresses
     */
    List<Address> findAllAddresses();

    /**
     * Updates an existing address.
     *
     * @param id      the id of the address to update
     * @param address the new address data
     * @return the updated address
     * @throws com.nter.evaluanter.exception.UserNotFoundException if the address is not found
     */
    Address updateAddress(Long id, Address address);

    /**
     * Deletes an address by its id.
     *
     * @param id the address id to delete
     * @throws com.nter.evaluanter.exception.UserNotFoundException if the address is not found
     */
    void deleteAddressById(Long id);
}
