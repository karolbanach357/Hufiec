package org.example.repository;


import org.example.entity.Harcerz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface HarcerzRepository extends JpaRepository<Harcerz, UUID> {
    List<Harcerz> findByDruzynaId(UUID druzynaId);
    Harcerz findByNazwisko(String nazwisko);;
}