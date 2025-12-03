package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transaksi")
public class Transaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transaksi")
    private Long idTransaksi;

    @ManyToOne
    @JoinColumn(name = "no_rek", nullable = false)
    private Rekening rekening;

    @Column(nullable = false)
    private Long jumlah;

    @Column(name = "jenis_transaksi", length = 50, nullable = false)
    private String jenisTransaksi;  

    @Column(length = 20, nullable = false)
    private String status;         

    @Column(length = 255)
    private String keterangan;    

    public Transaksi() {}

    public Transaksi(Rekening rekening, Long jumlah,
                     String jenisTransaksi, String status, String keterangan) {
        this.rekening = rekening;
        this.jumlah = jumlah;
        this.jenisTransaksi = jenisTransaksi;
        this.status = status;
        this.keterangan = keterangan;
    }


    public Long getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(Long idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public Rekening getRekening() {
        return rekening;
    }

    public void setRekening(Rekening rekening) {
        this.rekening = rekening;
    }

    public Long getJumlah() {
        return jumlah;
    }

    public void setJumlah(Long jumlah) {
        this.jumlah = jumlah;
    }

    public String getJenisTransaksi() {
        return jenisTransaksi;
    }

    public void setJenisTransaksi(String jenisTransaksi) {
        this.jenisTransaksi = jenisTransaksi;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }
}
