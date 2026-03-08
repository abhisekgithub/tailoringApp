package com.abhisek.tailoring.repository;

import com.abhisek.tailoring.model.ShopOwner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerUserRepository extends JpaRepository<ShopOwner, String> {
}
