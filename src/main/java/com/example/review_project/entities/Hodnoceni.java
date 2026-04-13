package com.example.review_project.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "hodnoceni",
        uniqueConstraints = @UniqueConstraint(columnNames = {"uzivatel_id", "podnik_id"}))
public class Hodnoceni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "uzivatel_id", nullable = false)
    private Integer uzivatelId;

    @Column(name = "podnik_id", nullable = false)
    private Integer podnikId;

    @Column(nullable = false)
    private Integer hodnota;

    private String komentar;

    // gettery a settery
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getUzivatelId() { return uzivatelId; }
    public void setUzivatelId(Integer uzivatelId) { this.uzivatelId = uzivatelId; }

    public Integer getPodnikId() { return podnikId; }
    public void setPodnikId(Integer podnikId) { this.podnikId = podnikId; }

    public Integer getHodnota() { return hodnota; }
    public void setHodnota(Integer hodnota) { this.hodnota = hodnota; }

    public String getKomentar() { return komentar; }
    public void setKomentar(String komentar) { this.komentar = komentar; }
}