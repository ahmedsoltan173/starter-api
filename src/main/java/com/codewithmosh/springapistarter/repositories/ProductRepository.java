package com.codewithmosh.springapistarter.repositories;

import com.codewithmosh.springapistarter.entities.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product,Long> {
}
