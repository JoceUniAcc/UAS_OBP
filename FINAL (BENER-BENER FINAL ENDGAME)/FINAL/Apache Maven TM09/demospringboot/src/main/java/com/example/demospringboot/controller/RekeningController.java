package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Nasabah;
import com.example.demospringboot.entity.Rekening;
import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.service.RekeningService;
import com.example.demospringboot.service.TransaksiService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/nasabah")
public class RekeningController {

    @Autowired
    private RekeningService rekeningService;

    @Autowired
    private TransaksiService transaksiService;

    private Nasabah getLoggedNasabah(HttpServletRequest req) {
        return (Nasabah) req.getSession().getAttribute("nasabahSession");
    }

    // form setor
    @GetMapping("/setor")
    public String formSetor(HttpServletRequest req, Model model) {

        Nasabah n = getLoggedNasabah(req);
        if (n == null) return "redirect:/signin/nasabah";

        Rekening r = rekeningService.getOrCreateRekening(n);
        model.addAttribute("rekening", r);
        return "setor";      
    }

    // proses setor
    @PostMapping("/setor")
    public String prosesSetor(@RequestParam("jumlah") Long jumlah,
                              HttpServletRequest req) {

        Nasabah n = getLoggedNasabah(req);
        if (n == null) return "redirect:/signin/nasabah";

        if (jumlah == null || jumlah <= 0) {
            return "redirect:/nasabah/setor";
        }

        rekeningService.setor(n, jumlah);

        Rekening r = rekeningService.getOrCreateRekening(n);

        Transaksi trxSetor = new Transaksi(
                r,
                jumlah,
                "SETOR",
                "BERHASIL",
                "Setor tunai"
        );
        transaksiService.simpan(trxSetor);
        return "redirect:/homenasabah";
    }
}
