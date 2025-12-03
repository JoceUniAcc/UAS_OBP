package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Rekening;
import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.repository.TransaksiRepository;

@Service
public class TransaksiService {

    @Autowired
    private TransaksiRepository transaksiRepo;

    public void simpan(Transaksi t) {
        transaksiRepo.save(t);
    }

    public List<Transaksi> getByRekening(Rekening r) {
        return transaksiRepo.findByRekening(r);
    }

    public void deleteByRekening(Rekening r) {
        List<Transaksi> list = transaksiRepo.findByRekening(r);
        transaksiRepo.deleteAll(list);
    }

    
}
