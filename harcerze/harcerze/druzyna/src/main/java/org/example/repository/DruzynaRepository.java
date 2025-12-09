package org.example.repository;

import org.example.entity.Druzyna;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface DruzynaRepository extends JpaRepository<Druzyna, UUID> {
    Druzyna findByName(String name);
}