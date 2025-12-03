package com.example.demospringboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Nasabah;
import com.example.demospringboot.repository.NasabahRepository;


@Service
public class NasabahService {

    @Autowired
    private NasabahRepository repo;

    public Nasabah findById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Nasabah save(Nasabah n) {
        return repo.save(n);
    }

    public void deleteById(int id) {
        repo.deleteById(id);
    }
}
