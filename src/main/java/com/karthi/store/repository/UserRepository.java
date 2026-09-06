package com.karthi.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.karthi.store.model.User;

public interface UserRepository extends JpaRepository<User,Integer> {

}
