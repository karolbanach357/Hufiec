package org.example.service;
import org.example.entity.Druzyna;
import org.example.repository.DruzynaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DruzynaService {

    private final DruzynaRepository druzynaRepository;

    public DruzynaService(DruzynaRepository druzynaRepository) {
        this.druzynaRepository = druzynaRepository;
    }

    public List<Druzyna> findAll() {
        return druzynaRepository.findAll();
    }

    public Druzyna getById(UUID id) {
        return druzynaRepository.findById(id).orElse(null);
    }


    public boolean delete(UUID id) {
        if (druzynaRepository.existsById(id)) {
            druzynaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Druzyna findbyName(String surname){
        Druzyna druzyna = druzynaRepository.findByName(surname);
        if (druzyna!=null){
            return druzyna;
        }
        return null;
    }

    public Druzyna save(Druzyna druzyna) {
        return druzynaRepository.save(druzyna);
    }
}
