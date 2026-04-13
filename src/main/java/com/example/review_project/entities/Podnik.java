package com.example.review_project.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "podniky")
public class Podnik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nazev;
    private String popis;

    @Column(name = "url_fotografie")
    private String urlFotografie;

    // getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNazev() { return nazev; }
    public void setNazev(String nazev) { this.nazev = nazev; }

    public String getPopis() { return popis; }
    public void setPopis(String popis) { this.popis = popis; }

    public String getUrlFotografie() { return urlFotografie; }
    public void setUrlFotografie(String urlFotografie) { this.urlFotografie = urlFotografie; }

    @Transient
    private double prumerneHodnoceni;

    public double getPrumerneHodnoceni() {
        return prumerneHodnoceni;
    }

    public void setPrumerneHodnoceni(double prumerneHodnoceni) {
        this.prumerneHodnoceni = prumerneHodnoceni;
    }
}