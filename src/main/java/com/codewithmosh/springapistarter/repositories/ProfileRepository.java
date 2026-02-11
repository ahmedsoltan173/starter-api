package com.codewithmosh.springapistarter.repositories;

import com.codewithmosh.springapistarter.entities.Profile;
import org.springframework.data.repository.CrudRepository;

public interface ProfileRepository extends CrudRepository<Profile,Long> {
}
