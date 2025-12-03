package com.example.demospringboot.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demospringboot.entity.Giro;
import com.example.demospringboot.entity.Nasabah;
import com.example.demospringboot.entity.Rekening;
import com.example.demospringboot.entity.Tabungan;
import com.example.demospringboot.repository.RekeningRepository;

@Service
public class RekeningService {

    @Autowired
    private RekeningRepository rekeningRepo;

    public Rekening getRekeningByNasabah(Nasabah n) {
        return rekeningRepo.findByNasabah(n);
    }

    public Rekening getRekeningByNoRek(long noRek) {
        return rekeningRepo.findByNoRek(noRek);
    }

    public List<Rekening> getAllRekening() {
        return rekeningRepo.findAll();
    }

    public Rekening save(Rekening r) {
        return rekeningRepo.save(r);
    }

    private long generateNomorRekening() {
        Long max = rekeningRepo.findMaxNoRek();
        long base = 8252400001L;

        if (max == null || max < base) {
            return base;
        }
        return max + 1;
    }

    public Rekening createRekeningForNasabah(Nasabah n, String jenisRekening) {
        Rekening existing = rekeningRepo.findByNasabah(n);
        if (existing != null) return existing;

        long noRekBaru = generateNomorRekening();
        String jenis = jenisRekening.toUpperCase();

        if ("GIRO".equals(jenis)) {
            Giro g = new Giro();
            g.setNoRek(noRekBaru);
            g.setSaldo(0L);
            g.setNasabah(n);
            g.setJenisRekening("GIRO");
            g.setSaldoMinimum(1_000_000L);   
            return rekeningRepo.save(g);
        } else {
            // default TABUNGAN
            Tabungan t = new Tabungan();
            t.setNoRek(noRekBaru);
            t.setSaldo(0L);
            t.setNasabah(n);
            t.setJenisRekening("TABUNGAN");
            t.setBunga(0L);               
            return rekeningRepo.save(t);
        }
    }

    public Rekening getOrCreateRekening(Nasabah n) {
        Rekening r = rekeningRepo.findByNasabah(n);
        if (r == null) {
            r = createRekeningForNasabah(n, "TABUNGAN");
        }
        return r;
    }

    // proses SETOR
    public void setor(Nasabah n, Long jumlah) {
        Rekening r = getOrCreateRekening(n);
        r.setSaldo(r.getSaldo() + jumlah);
        rekeningRepo.save(r);
    }

    // hapus rekening
    public void delete(Rekening r) {
        rekeningRepo.delete(r);
    }

    // cari rekening
    public List<Rekening> searchRekening(String keyword) {
        List<Rekening> all = rekeningRepo.findAll();

        if (keyword == null || keyword.isBlank()) {
            return all;
        }

        String lower = keyword.toLowerCase();

        return all.stream()
                .filter(r -> {
                    String noRekStr = String.valueOf(r.getNoRek());
                    String nama = (r.getNasabah() != null && r.getNasabah().getNama() != null)
                            ? r.getNasabah().getNama().toLowerCase()
                            : "";
                    return noRekStr.contains(lower) || nama.contains(lower);
                })
                .toList();
    }
}
