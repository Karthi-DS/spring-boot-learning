package com.karthi.store.repository;

import com.karthi.store.model.UserProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProductRepository extends JpaRepository<UserProduct,Integer> {
}
