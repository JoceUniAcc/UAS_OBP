package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Nasabah;
import com.example.demospringboot.entity.Rekening;
import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.service.RekeningService;
import com.example.demospringboot.service.TabunganService;
import com.example.demospringboot.service.TransaksiService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/nasabah")
public class NasabahTransaksiController {

    @Autowired
    private RekeningService rekeningService;
    @Autowired
    private TransaksiService transaksiService;
    @Autowired
    private TabunganService tabunganService;

    /** Helper: ambil nasabah yang sedang login dari session */
    private Nasabah getLoggedNasabah(HttpServletRequest req) {
        return (Nasabah) req.getSession().getAttribute("nasabahSession");
    }

    // form transfer
    @GetMapping("/transfer")
    public String showTransferForm(Model model,
                                   HttpServletRequest req,
                                   @ModelAttribute("statusMessage") String statusMessage) {

        Nasabah n = getLoggedNasabah(req);
        if (n == null) {
            return "redirect:/signin/nasabah";
        }

        Rekening rekeningSumber = rekeningService.getRekeningByNasabah(n);
        List<Rekening> semuaRekening = rekeningService.getAllRekening();
        model.addAttribute("rekeningSumber", rekeningSumber);
        model.addAttribute("semuaRekening", semuaRekening);
        model.addAttribute("statusMessage", statusMessage);
        return "transfer"; // transfer.html
    }

    // proses transfer
    @PostMapping("/transfer")
    public String prosesTransfer(@RequestParam("noRekTujuan") Long noRekTujuan,
                                 @RequestParam("jumlah") Long jumlah,
                                 @RequestParam("jenisTransaksi") String jenisTransaksi,
                                 HttpServletRequest req,
                                 RedirectAttributes redirectAttributes) {

        Nasabah n = getLoggedNasabah(req);
        if (n == null) {
            return "redirect:/signin/nasabah";
        }

        Rekening sumber = rekeningService.getRekeningByNasabah(n);
        Rekening tujuan = rekeningService.getRekeningByNoRek(noRekTujuan);

        String status;
        String keterangan;

        if (sumber == null || tujuan == null) {
            status = "GAGAL";
            keterangan = "Rekening tidak ditemukan";
        } else if (jumlah == null || jumlah <= 0) {
            status = "GAGAL";
            keterangan = "Jumlah tidak valid";
        } else if (sumber.getSaldo() < jumlah) {
            status = "GAGAL";
            keterangan = "Saldo tidak cukup";
        } else {
            // kurangi & tambahkan saldo
            sumber.setSaldo(sumber.getSaldo() - jumlah);
            tujuan.setSaldo(tujuan.getSaldo() + jumlah);

            rekeningService.save(sumber);
            rekeningService.save(tujuan);

            status = "BERHASIL";
            keterangan = "Transfer ke " + tujuan.getNoRek();
        }

        Transaksi trx = new Transaksi(
                sumber,             
                jumlah,
                jenisTransaksi,
                status,
                keterangan
        );
        transaksiService.simpan(trx);

        redirectAttributes.addFlashAttribute(
                "statusMessage",
                "Status transfer: " + status + " (" + keterangan + ")"
        );

        return "redirect:/nasabah/transfer";
    }

    // riwayat
    @GetMapping("/riwayat")
    public String riwayat(Model model, HttpServletRequest req) {

        Nasabah n = getLoggedNasabah(req);
        if (n == null) {
            return "redirect:/signin/nasabah";
        }

        Rekening rekening = rekeningService.getRekeningByNasabah(n);
        List<Transaksi> list = transaksiService.getByRekening(rekening);

        model.addAttribute("rekening", rekening);
        model.addAttribute("transaksiList", list);

        return "riwayat"; // riwayat.html
    }

    // hitung bunga untuk rekening tabungan
    @GetMapping("/hitung-bunga")
    public String showHitungBunga(HttpServletRequest req, Model model) {

        Nasabah n = getLoggedNasabah(req);
        if (n == null) {
            return "redirect:/signin/nasabah";
        }

        Rekening r = rekeningService.getRekeningByNasabah(n);
        if (r == null) {
            r = rekeningService.getOrCreateRekening(n);
        }

        if ("GIRO".equalsIgnoreCase(r.getJenisRekening())) {
            return "redirect:/nasabah/saldo-minimum";
        }

        long saldo = (r.getSaldo() == null) ? 0L : r.getSaldo();
        double rateTahunan = 0.03;
        double bungaPerTahun  = saldo * rateTahunan;
        double bungaPerBulan  = saldo * rateTahunan / 12.0;
        double saldoSetahun   = saldo + bungaPerTahun;
        double saldoSebulan   = saldo + bungaPerBulan;

        tabunganService.updateBunga(r.getNoRek(), (long) bungaPerTahun);

        model.addAttribute("rekening", r);
        model.addAttribute("saldo", saldo);
        model.addAttribute("rateTahunan", rateTahunan * 100);   // persen
        model.addAttribute("bungaPerTahun", bungaPerTahun);
        model.addAttribute("bungaPerBulan", bungaPerBulan);
        model.addAttribute("saldoSetahun", saldoSetahun);
        model.addAttribute("saldoSebulan", saldoSebulan);
        return "hitungbunga"; 
    }

    // saldo minimum rekening Giro
    @GetMapping("/saldo-minimum")
    public String showSaldoMinimum(HttpServletRequest req, Model model) {

        Nasabah n = getLoggedNasabah(req);
        if (n == null) {
            return "redirect:/signin/nasabah";
        }

        Rekening r = rekeningService.getOrCreateRekening(n);

        long saldoMinimum = 1_000_000L; // contoh 1 juta
        long saldoSekarang = (r.getSaldo() == null) ? 0L : r.getSaldo();

        boolean memenuhi = saldoSekarang >= saldoMinimum;
        model.addAttribute("rekening", r);
        model.addAttribute("saldo", saldoSekarang);
        model.addAttribute("saldoMinimum", saldoMinimum);
        model.addAttribute("memenuhi", memenuhi);
        return "saldominimum"; 
    }

}
