package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
public class Giro extends Rekening {

    @Column(name = "saldo_minimum")
    private Long saldoMinimum;

    public void setSaldoMinimum(Long saldoMinimum) {
    this.saldoMinimum = saldoMinimum;
    }
    public Long getSaldoMinimum() {
    return saldoMinimum;
    }
}
