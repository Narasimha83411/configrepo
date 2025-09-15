package com.address_ms.codesnippet.repository;

import com.address_ms.codesnippet.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddresRepo extends JpaRepository<Address,Long> {

}
