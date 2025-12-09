package org.example.service;

import jakarta.transaction.Transactional;
import org.example.entity.Harcerz;
import org.example.repository.HarcerzRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class HarcerzService {
    private final HarcerzRepository harcerzRepository;

    public HarcerzService(HarcerzRepository harcerzRepository) {
        this.harcerzRepository = harcerzRepository;
    }

    public List<Harcerz> findAll() {
        return harcerzRepository.findAll();
    }

    public Harcerz findById(UUID druzynaId) {
        return harcerzRepository.findById(druzynaId).orElse(null);
    }

    public Harcerz findByNazwisko(String nazwisko){
        return harcerzRepository.findByNazwisko(nazwisko);
    }
    public Harcerz save(Harcerz harcerz) {
        return harcerzRepository.save(harcerz);
    }

    public void deleteById(UUID id) {
        harcerzRepository.deleteById(id);
    }

    public List<Harcerz> findByDruzynaId(UUID druzynaId){
        return harcerzRepository.findByDruzynaId(druzynaId);
    }
}
