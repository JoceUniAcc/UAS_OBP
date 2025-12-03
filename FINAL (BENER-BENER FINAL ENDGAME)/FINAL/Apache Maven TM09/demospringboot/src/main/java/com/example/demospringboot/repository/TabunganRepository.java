package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demospringboot.entity.Tabungan;

public interface TabunganRepository extends JpaRepository<Tabungan, Long> {

}
