package com.codewithmosh.springapistarter.repositories;

import com.codewithmosh.springapistarter.entities.Category;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends CrudRepository<Category,Long> {
}
