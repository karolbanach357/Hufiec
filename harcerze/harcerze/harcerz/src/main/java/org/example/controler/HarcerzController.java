package org.example.controler;

import org.example.dto.*;
import org.example.entity.Harcerz;
import org.example.service.HarcerzService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.example.dto.HarcerzListDTO.*;


import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/harcerze")
public class HarcerzController {

    private final HarcerzService harcerzService;

    public HarcerzController(HarcerzService harcerzService) {
        this.harcerzService = harcerzService;
    }

    @GetMapping
    public List<HarcerzListDTO> getAllHarcerze() {
        return harcerzService.findAll().stream()
                .map(h -> new HarcerzListDTO(
                        h.getId(),
                        h.getImie(),
                        h.getNazwisko(),
                        h.getStopien()))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Harcerz> getHarcerz(@PathVariable UUID id){
        Harcerz harcerz = harcerzService.findById(id);
        return harcerz != null ? ResponseEntity.ok(harcerz) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Harcerz> updateHarcerz(@PathVariable UUID id, @RequestBody Harcerz updated){
        Harcerz existing = harcerzService.findById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setImie(updated.getImie());
        existing.setNazwisko(updated.getNazwisko());
        existing.setStopien(updated.getStopien());
        harcerzService.save(existing);
        return ResponseEntity.ok(existing);
    }

    @GetMapping("/harcerze/druzyna/{druzynaId}")
    public ResponseEntity<List<HarcerzListDTO>> getHarcerzeByDruzynaID(@PathVariable UUID druzynaId) {
        //
        //  "KONTYNUACJA" funkcji znajduje się w autorze - komunikacja miedzy portami.
        //
        //pathvariable bierze wartość z naszego id i zamienia ją na uuid
        //responseentity jest stricte na restapi zeby bylo nam łatwo zwracac odpowiedzi (np 200 OK i reszta danych,
        //albo błędy. bez tego CHYBA może się wywalić jak coś pójdzie nie tak
        List<Harcerz> harcerze = harcerzService.findByDruzynaId(druzynaId);

        if (harcerze.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        List<HarcerzListDTO> harcerzDTOs = harcerze.stream()
                .map(h -> new HarcerzListDTO(
                        h.getId(),
                        h.getImie(),
                        h.getNazwisko(),
                        h.getStopien()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(harcerzDTOs);
    }

    @PostMapping("/druzyny/{druzynaId}/harcerze")
    public ResponseEntity<?> addHarcerz(@PathVariable UUID druzynaId, @RequestBody HarcerzCreateUpdateDTO dto){
        Harcerz harcerz = new Harcerz(UUID.randomUUID(), dto.getImie(), dto.getNazwisko(), dto.getStopien(), druzynaId);
        harcerzService.save(harcerz);
        return ResponseEntity.status(201).body(
                new HarcerzReadDTO(harcerz.getId(), harcerz.getImie(), harcerz.getNazwisko(), harcerz.getStopien())
        );
    }


    @DeleteMapping("/harcerze/{nazwisko}")
    public ResponseEntity<Void> deleteBook(@PathVariable String nazwisko) {
        Harcerz harcerz = harcerzService.findByNazwisko(nazwisko);
        if (harcerz == null) {
            return ResponseEntity.notFound().build();
        }
        UUID id = harcerz.getId();
        harcerzService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/harcerze/druzyny/{druzynaId}")
    public ResponseEntity<Void> deleteDruzyna(@PathVariable UUID druzynaId){
        List<Harcerz> harcerze = harcerzService.findByDruzynaId(druzynaId);

        if (harcerze.isEmpty()) {
            return ResponseEntity.noContent().build(); // różnica: autor istnieje, ale bez książek
        }

        UUID id;
        for (Harcerz harcerz : harcerze){
            id=harcerz.getId();
            harcerzService.deleteById(id);
        }
        return ResponseEntity.noContent().build();
    }
}
