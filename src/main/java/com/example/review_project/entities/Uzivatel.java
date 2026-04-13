package com.example.review_project.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "uzivatele")
public class Uzivatel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String heslo;

    // gettery a settery
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getHeslo() { return heslo; }
    public void setHeslo(String heslo) { this.heslo = heslo; }
}