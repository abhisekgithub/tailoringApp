package com.abhisek.tailoring.repository;

import com.abhisek.tailoring.model.ShopOwner;
import com.abhisek.tailoring.model.ShopWorker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkerUserRepository extends JpaRepository<ShopWorker, String> {
    public Optional<ShopWorker> findByUserId(String id);
}
