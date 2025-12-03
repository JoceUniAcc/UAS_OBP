package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
public class Tabungan extends Rekening {

    @Column(name = "bunga")
    private Long bunga;

    public void setBunga(Long bunga) {
    this.bunga = bunga;
    }
    public Long getBunga() {
    return bunga;
    }
}
