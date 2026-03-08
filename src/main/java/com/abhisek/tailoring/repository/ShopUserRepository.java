package com.abhisek.tailoring.repository;

import com.abhisek.tailoring.model.ShopUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShopUserRepository extends JpaRepository<ShopUser, String> {
   Optional<ShopUser> findByEmail(String username);
    Optional<ShopUser> findByUserId(String uuId);
}
