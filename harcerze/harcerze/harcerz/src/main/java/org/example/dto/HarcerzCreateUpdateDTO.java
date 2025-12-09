package org.example.dto;


import org.example.entity.StopienHarcerza;

public class HarcerzCreateUpdateDTO {
    private String imie;
    private String nazwisko;
    private StopienHarcerza stopien;
    private String nazwaDruzyny;

    public HarcerzCreateUpdateDTO() {}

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

    public String getNazwaDruzyny() {
        return nazwaDruzyny;
    }

    public void setNazwaDruzyny(String nazwaDruzyny) {
        this.nazwaDruzyny = nazwaDruzyny;
    }
}