package org.example;


import org.example.dto.DruzynaListDTO;
import org.example.entity.Harcerz;
import org.example.entity.StopienHarcerza;
import org.example.service.HarcerzService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.*;

@Service
public class DataInitializer implements CommandLineRunner{
    private final HarcerzService harcerzService;
    private final WebClient webClient;


    public DataInitializer(HarcerzService harcerzService, WebClient.Builder webClientBuilder) {
        this.harcerzService = harcerzService;
        this.webClient = webClientBuilder.baseUrl("http://localhost:8081/api/druzyny").build();
    }


    @Override
    public void run(String... args) throws Exception {
        List<DruzynaListDTO> druzyny;
        try {
            druzyny = webClient.get()
                    .uri("")
                    .retrieve()
                    .bodyToFlux(DruzynaListDTO.class)
                    .collectList()
                    .block();

        } catch (WebClientResponseException e) {
            System.out.println("Warning: Could not fetch authors from category service, skipping initialization.");
            return;
        }

        if (druzyny == null || druzyny.isEmpty()) {
            System.out.println("druzyn brak xd");
            return;
        }

        Map<String, UUID> druzynaMap = new HashMap<>();
        for (DruzynaListDTO d : druzyny) {
            druzynaMap.put(d.getNazwa(), d.getId());
        }

        List<Harcerz> harcerze = new ArrayList<>();

        harcerze = createHarc(druzynaMap);
        for (Harcerz harcerz : harcerze) {
            if (harcerz.getId_druzyny() == null) {
                System.out.println("cos poszlo nie tak z dodawaniem id druzyny" + harcerz.getNazwisko());
                continue;
            }

            harcerzService.save(harcerz);
            System.out.println("zapisano " + harcerz.getNazwisko());
        }

        System.out.println("finito");
    }

    private static List<Harcerz> createHarc(Map<String, UUID> druzynaMap) {
        List<Harcerz> harcerze = new ArrayList<>();

        Harcerz h1 = new Harcerz(UUID.randomUUID(),"Karol","Banach", StopienHarcerza.HR,druzynaMap.get("Remedium"));
        harcerze.add(h1);
        Harcerz h2 = new Harcerz(UUID.randomUUID(),"Jasiu","Prejzner", StopienHarcerza.HR,druzynaMap.get("Remedium"));
        harcerze.add(h2);
        Harcerz h3 = new Harcerz(UUID.randomUUID(),"Antek","Banan", StopienHarcerza.CWIK,druzynaMap.get("Zdobywcy"));
        harcerze.add(h3);
        Harcerz h4 = new Harcerz(UUID.randomUUID(),"Michał","Piotrowicz", StopienHarcerza.HO,druzynaMap.get("Zdobywcy"));
        harcerze.add(h4);
        Harcerz h5 = new Harcerz(UUID.randomUUID(),"Kuba","Cybulski", StopienHarcerza.WYWIADOWCA,druzynaMap.get("Odkrywcy"));
        harcerze.add(h5);
        Harcerz h6 = new Harcerz(UUID.randomUUID(),"Lukasz","Spychala", StopienHarcerza.HR,druzynaMap.get("Odkrywcy"));
        harcerze.add(h6);
        return harcerze;
    }
}
