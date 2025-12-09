package org.example.controler;


import org.example.entity.Harcerz;
import org.example.service.HarcerzService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/internal/druzyny")
public class DruzynaSyncController {
    private final HarcerzService harcerzService;

    public DruzynaSyncController(HarcerzService harcerzService) {
        this.harcerzService = harcerzService;
    }

    // gdy dodano druzyne w category-management
    @PostMapping
    public ResponseEntity<Void> handleAuthorAdded(@RequestBody Map<String, Object> druzynaData) {
        System.out.println("nowa druzyna: " + druzynaData);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{druzynaId}")
    public ResponseEntity<Void> handleDruzynaDeleted(@PathVariable UUID druzynaId){
        System.out.println("usuwamy druzyna "+ druzynaId);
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
