package org.example.controler;


import org.example.dto.DruzynaDTO;
import org.example.entity.Druzyna;
import org.example.service.DruzynaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/druzyny")
public class DruzynaController {
    private final DruzynaService druzynaService;
    private final WebClient webClient = WebClient.create("http://localhost:8082"); // dla harcerzy

    public DruzynaController(DruzynaService druzynaService){
        this.druzynaService = druzynaService;
    }

    @GetMapping
    public ResponseEntity<List<DruzynaDTO>> getAll(){
        List<DruzynaDTO> list = druzynaService.findAll()
                .stream()
                .map(d -> new DruzynaDTO(d.getId(), d.getNazwaDruzyny(), d.getNumerDruzyny()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }
    @GetMapping("/{name}")
    public ResponseEntity<DruzynaDTO> getDruzyna(@PathVariable String name){
        Druzyna druzyna = druzynaService.findbyName(name);
        if (druzyna == null) {
            return ResponseEntity.notFound().build();
        }

        DruzynaDTO dto = new DruzynaDTO(
                druzyna.getId(),
                druzyna.getNazwaDruzyny(),
                druzyna.getNumerDruzyny()
        );
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<?> createDruzyna(@RequestBody DruzynaDTO dto) {
        Druzyna druzyna = new Druzyna(UUID.randomUUID(), dto.getNazwa(), dto.getNumer());
        druzynaService.save(druzyna);

        return ResponseEntity.status(201).body(
                new DruzynaDTO(druzyna.getId(), druzyna.getNazwaDruzyny(), druzyna.getNumerDruzyny())
        );
    }

    @PutMapping("/{name}")
    public ResponseEntity<DruzynaDTO> updateDruzyna(@PathVariable String name,@RequestBody DruzynaDTO dto){
        Druzyna existing = druzynaService.findbyName(name);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        existing.setNazwaDruzyny(dto.getNazwa());
        existing.setNumerDruzyny(dto.getNumer());
        druzynaService.save(existing);

        return ResponseEntity.ok(new DruzynaDTO(existing.getId(), existing.getNazwaDruzyny(), existing.getNumerDruzyny()));
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteDruzyna(@PathVariable String name) {
        Druzyna druzyna = druzynaService.findbyName(name);
        if (druzyna == null) {
            return ResponseEntity.notFound().build();
        }
        UUID id = druzyna.getId();
        webClient.delete().uri("/internal/druzyny/{druzynaId}", id).retrieve()
                .toBodilessEntity().block();

        druzynaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{name}/harcerze")
    public ResponseEntity<?> getHarcerzByDruzyna(@PathVariable String surname){
        Druzyna druzyna = druzynaService.findbyName(surname);
        if (druzyna==null){
            return ResponseEntity.notFound().build();
        }

        List<DruzynaDTO> harcerze = webClient.get()
                .uri("/api/harcerze/druzyny/{druzynaId}", druzyna.getId())
                .retrieve()
                .bodyToFlux(DruzynaDTO.class)
                .collectList()
                .block();
        if (harcerze == null || harcerze.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(harcerze);
    }

    @PostMapping("/{name}/harcerze")
    public ResponseEntity<?> addHarcerz(@PathVariable String surname, @RequestBody DruzynaDTO dto) {

        Druzyna druzyna = druzynaService.findbyName(surname);
        if (druzyna == null) {
            return ResponseEntity.notFound().build(); // 404, nie ma takiego
        }

        DruzynaDTO createdHarcerz = webClient.post()
                .uri("/api/druzyny/{druzynaId}/harcerze", druzyna.getId())
                .bodyValue(dto)
                .retrieve()
                .bodyToMono(DruzynaDTO.class)
                .block();

        if (createdHarcerz == null) {
            return ResponseEntity.internalServerError().build();
        }
        return ResponseEntity.status(201).body(createdHarcerz);
    }


}
