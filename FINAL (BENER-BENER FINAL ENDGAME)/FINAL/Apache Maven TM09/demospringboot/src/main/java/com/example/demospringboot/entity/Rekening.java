package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Rekening {

    @Id
    @Column(name = "no_rek")
    private Long noRek;   

    private Long saldo = 0L;

    @ManyToOne
    @JoinColumn(name = "id_nasabah")
    private Nasabah nasabah;

    @Column(name = "jenis_rekening")
    private String jenisRekening; 

    // setter dan getter
    public Long getNoRek() {
        return noRek;
    }

    public void setNoRek(Long noRek) {
        this.noRek = noRek;
    }

    public Long getSaldo() {
        return saldo;
    }

    public void setSaldo(Long saldo) {
        this.saldo = saldo;
    }

    public Nasabah getNasabah() {
        return nasabah;
    }

    public void setNasabah(Nasabah nasabah) {
        this.nasabah = nasabah;
    }

    public String getJenisRekening() {
        return jenisRekening;
    }

    public void setJenisRekening(String jenisRekening) {
        this.jenisRekening = jenisRekening;
    }
}
