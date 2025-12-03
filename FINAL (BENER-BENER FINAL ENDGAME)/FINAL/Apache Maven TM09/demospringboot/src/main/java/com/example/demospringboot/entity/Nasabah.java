package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Nasabah extends Person {

    @NotNull
    @Size(min = 5, max = 100)
    private String alamat;

    public Nasabah() {
        super();
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getAlamat() {
        return alamat;
    }
}
