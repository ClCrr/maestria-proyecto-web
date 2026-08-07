package com.univo.backend_app.repositories;

import com.univo.backend_app.models.RelicDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface RelicRepository extends JpaRepository<RelicDTO, Long> {

    Optional<RelicDTO> findByName(String name);

}