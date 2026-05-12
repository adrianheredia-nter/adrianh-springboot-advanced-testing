package com.nter.evaluanter.repository;

import com.nter.evaluanter.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Address persistence operations.
 * Extends JpaRepository to provide standard CRUD operations.
 */
@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
}
