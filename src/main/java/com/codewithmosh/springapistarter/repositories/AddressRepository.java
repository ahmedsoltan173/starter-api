package com.codewithmosh.springapistarter.repositories;

import com.codewithmosh.springapistarter.entities.Address;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepository extends CrudRepository<Address,Long> {
}
