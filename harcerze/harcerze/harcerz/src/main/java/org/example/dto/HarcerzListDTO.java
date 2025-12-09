package org.example.dto;



import org.example.entity.StopienHarcerza;

import java.util.UUID;

public class HarcerzListDTO {
    private UUID id;
    private String imie;
    private String nazwisko;
    private StopienHarcerza stopien;

    public HarcerzListDTO() {}

    public HarcerzListDTO(UUID id, String imie, String nazwisko, StopienHarcerza stopien) {
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.stopien = stopien;
    }
    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }

    public String getImie() {
        return imie;
    }
    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }
    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public StopienHarcerza getStopien() {
        return stopien;
    }
    public void setStopien(StopienHarcerza stopien) {
        this.stopien = stopien;
    }
}
