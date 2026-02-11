package com.codewithmosh.springapistarter.repositories;

import com.codewithmosh.springapistarter.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository  extends JpaRepository<User,Long> {

}
