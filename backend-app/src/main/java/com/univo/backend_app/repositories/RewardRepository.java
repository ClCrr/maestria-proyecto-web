package com.univo.backend_app.repositories;

import com.univo.backend_app.models.RewardDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RewardRepository extends JpaRepository<RewardDTO, Long> {
}