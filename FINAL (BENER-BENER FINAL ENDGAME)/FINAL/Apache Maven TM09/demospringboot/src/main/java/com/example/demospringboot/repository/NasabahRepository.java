package com.example.demospringboot.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demospringboot.entity.Nasabah;

public interface NasabahRepository extends JpaRepository<Nasabah, Integer> {

    Nasabah findByNama(String nama);
}
