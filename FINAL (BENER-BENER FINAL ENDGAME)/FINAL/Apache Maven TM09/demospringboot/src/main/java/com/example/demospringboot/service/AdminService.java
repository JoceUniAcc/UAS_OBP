package com.example.demospringboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Admin;
import com.example.demospringboot.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repo;

    public Admin findById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Admin findByNama(String nama) {
        return repo.findByNama(nama);
    }

    public Admin save(Admin admin) {
        return repo.save(admin);
    }
}

