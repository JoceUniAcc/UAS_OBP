package com.example.demospringboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demospringboot.entity.Nasabah;
import com.example.demospringboot.entity.Rekening;

public interface RekeningRepository extends JpaRepository<Rekening, Long> {

    Rekening findByNasabah(Nasabah nasabah);

    Rekening findByNoRek(long noRek);

    @Query("SELECT MAX(r.noRek) FROM Rekening r")
    Long findMaxNoRek();

    List<Rekening> findAll();
}
