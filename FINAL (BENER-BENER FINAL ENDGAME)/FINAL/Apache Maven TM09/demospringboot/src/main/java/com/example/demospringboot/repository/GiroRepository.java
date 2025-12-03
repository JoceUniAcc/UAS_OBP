package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demospringboot.entity.Giro;

public interface GiroRepository extends JpaRepository<Giro, Long> {
}
