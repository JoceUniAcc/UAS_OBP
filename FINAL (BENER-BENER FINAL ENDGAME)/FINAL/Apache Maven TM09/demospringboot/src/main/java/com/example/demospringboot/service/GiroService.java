package com.example.demospringboot.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Giro;
import com.example.demospringboot.repository.GiroRepository;

@Service
public class GiroService {

    @Autowired
    private GiroRepository giroRepo;

    public Giro getByNoRek(Long noRek) {
        Optional<Giro> opt = giroRepo.findById(noRek);
        return opt.orElse(null);
    }

    public Giro updateSaldoMinimum(Long noRek, Long salminBaru) {
        Giro g = getByNoRek(noRek);
        if (g == null) return null;

        g.setSaldoMinimum(salminBaru);
        return giroRepo.save(g);
    }

    public void deleteByNoRek(Long noRek) {
        if (giroRepo.existsById(noRek)) {
            giroRepo.deleteById(noRek);
        }
    }
}
