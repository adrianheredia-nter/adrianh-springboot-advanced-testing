package com.nter.evaluanter.service.impl;

import com.nter.evaluanter.entity.UserEntity;
import com.nter.evaluanter.exception.UserAlreadyExistsException;
import com.nter.evaluanter.exception.UserNotFoundException;
import com.nter.evaluanter.repository.UserEntityRepository;
import com.nter.evaluanter.service.UserEntityService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the UserEntityService interface.
 * Provides business logic for user operations including
 * creation, retrieval, and deletion.
 */
@Service
public class UserEntityServiceImpl implements UserEntityService {

    private final UserEntityRepository userEntityRepository;

    /**
     * Constructor injection for the user repository.
     *
     * @param userEntityRepository the user repository
     */
    public UserEntityServiceImpl(UserEntityRepository userEntityRepository) {
        this.userEntityRepository = userEntityRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UserEntity createUser(UserEntity userEntity) {
        if (userEntityRepository.existsByEmail(userEntity.getEmail())) {
            throw new UserAlreadyExistsException("User with email " + userEntity.getEmail() + " already exists");
        }
        return userEntityRepository.save(userEntity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UserEntity findUserById(Long id) {
        return userEntityRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User with id " + id + " not found"));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public UserEntity findUserByEmail(String email) {
        return userEntityRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User with email " + email + " not found"));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<UserEntity> findAllUsers() {
        return userEntityRepository.findAll();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteUserById(Long id) {
        if (!userEntityRepository.existsById(id)) {
            throw new UserNotFoundException("User with id " + id + " not found");
        }
        userEntityRepository.deleteById(id);
    }
}
