package com.nter.evaluanter.service.impl;

import com.nter.evaluanter.entity.Address;
import com.nter.evaluanter.exception.UserNotFoundException;
import com.nter.evaluanter.repository.AddressRepository;
import com.nter.evaluanter.service.AddressService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the AddressService interface.
 * Provides business logic for address operations including
 * creation, retrieval, updating, and deletion.
 */
@Service
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    /**
     * Constructor injection for the address repository.
     *
     * @param addressRepository the address repository
     */
    public AddressServiceImpl(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Address createAddress(Address address) {
        return addressRepository.save(address);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Address findAddressById(Long id) {
        return addressRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Address with id " + id + " not found"));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Address> findAllAddresses() {
        return addressRepository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Address updateAddress(Long id, Address address) {
        Address existingAddress = addressRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Address with id " + id + " not found"));
        existingAddress.setStreet(address.getStreet());
        existingAddress.setCity(address.getCity());
        existingAddress.setState(address.getState());
        existingAddress.setZipCode(address.getZipCode());
        return addressRepository.save(existingAddress);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteAddressById(Long id) {
        if (!addressRepository.existsById(id)) {
            throw new UserNotFoundException("Address with id " + id + " not found");
        }
        addressRepository.deleteById(id);
    }
}
