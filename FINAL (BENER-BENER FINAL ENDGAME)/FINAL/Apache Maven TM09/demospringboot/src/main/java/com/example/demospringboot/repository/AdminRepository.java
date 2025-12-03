package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demospringboot.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {
    Admin findByNama(String nama);
}
