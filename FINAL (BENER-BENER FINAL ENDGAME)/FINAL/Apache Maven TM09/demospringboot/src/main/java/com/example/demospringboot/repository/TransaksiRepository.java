package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Rekening;
import com.example.demospringboot.entity.Transaksi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransaksiRepository extends JpaRepository<Transaksi, Long> {
    List<Transaksi> findByRekening(Rekening rekening);
}
