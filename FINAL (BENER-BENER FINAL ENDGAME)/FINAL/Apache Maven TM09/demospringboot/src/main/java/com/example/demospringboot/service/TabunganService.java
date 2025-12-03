package com.example.demospringboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Tabungan;
import com.example.demospringboot.repository.TabunganRepository;

@Service
public class TabunganService {

    @Autowired
    private TabunganRepository tabunganRepo;

    public Tabungan getByNoRek(Long noRek) {
        return tabunganRepo.findById(noRek).orElse(null);
    }

    public Tabungan buatTabunganAwal(Long noRek) {
        Tabungan t = new Tabungan();
        t.setNoRek(noRek);  
        t.setBunga(0L);     
        return tabunganRepo.save(t);
    }


    public Tabungan updateBunga(Long noRek, Long bungaBaru) {

        Tabungan t = tabunganRepo.findById(noRek).orElse(null);

        if (t == null) {
            t = new Tabungan();
            t.setNoRek(noRek);
        }

        t.setBunga(bungaBaru);
        return tabunganRepo.save(t);
    }

    public void deleteByNoRek(Long noRek) {
        tabunganRepo.deleteById(noRek);
    }
}
