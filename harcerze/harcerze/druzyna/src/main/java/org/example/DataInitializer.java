package org.example;

import org.example.entity.Druzyna;
import org.example.service.DruzynaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Order(1)
public class DataInitializer implements CommandLineRunner {

    private final DruzynaService druzynaService;

    public DataInitializer(DruzynaService druzynaService) {
        this.druzynaService = druzynaService;
    }

    @Override
    public void run(String... args) {
        if (druzynaService.findAll().isEmpty()) {

            Druzyna odkrywcy = new Druzyna(UUID.randomUUID(),"Odkrywcy",35);
            Druzyna legion = new Druzyna(UUID.randomUUID(),"Legion",49);
            Druzyna zdobywcy = new Druzyna(UUID.randomUUID(),"Zdobywcy",77);
            Druzyna remedium = new Druzyna(UUID.randomUUID(),"Remedium",7);
            Druzyna orkan = new Druzyna(UUID.randomUUID(),"Orkan",62);


            druzynaService.save(odkrywcy);
            druzynaService.save(legion);
            druzynaService.save(zdobywcy);
            druzynaService.save(remedium);
            druzynaService.save(orkan);

            System.out.println("Wstawiono Druzyny do bazy.");
        }
    }
}

