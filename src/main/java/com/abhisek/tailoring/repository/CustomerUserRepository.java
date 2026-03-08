package com.abhisek.tailoring.repository;

import com.abhisek.tailoring.model.ShopCustomer;
import com.abhisek.tailoring.model.ShopUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerUserRepository extends JpaRepository<ShopCustomer, String> {
}
