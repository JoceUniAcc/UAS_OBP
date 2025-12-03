package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demospringboot.entity.Admin;
import com.example.demospringboot.entity.Nasabah;
import com.example.demospringboot.entity.Rekening;
import com.example.demospringboot.service.AdminService;
import com.example.demospringboot.service.NasabahService;
import com.example.demospringboot.service.RekeningService;
import com.example.demospringboot.service.TabunganService;
import com.example.demospringboot.service.TransaksiService;
import com.example.demospringboot.service.GiroService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class PersonController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private NasabahService nasabahService;
    @Autowired
    private RekeningService rekeningService;
    @Autowired
    private TabunganService tabunganService;
    @Autowired
    private GiroService giroService;
    @Autowired
    private TransaksiService transaksiService;

    //home
    @GetMapping({"/", "/home"})
    public String homePage() {
        return "home";
    }

    // sign in menu
    @GetMapping("/signin")
    public String signinSelectRole() {
        return "signin";
    }

    // sign in admin
    @GetMapping("/signin/admin")
    public String loginAdminPage(Model model) {
        model.addAttribute("admin", new Admin());
        return "signinadmin";
    }

    @PostMapping("/signin/admin")
    public String loginAdmin(@RequestParam("id") Integer id,
                            @RequestParam("nama") String nama,
                            @RequestParam("password") String password,
                            HttpServletRequest req) {

        Admin admin = adminService.findById(id);   

        if (admin != null && admin.login(id, nama, password)) {
            req.getSession().setAttribute("adminSession", admin);
            return "redirect:/admin/home";
        }

        return "redirect:/signin/admin?error"; 
    }




    @GetMapping("/logout/admin")
    public String logoutAdmin(HttpServletRequest req) {
        req.getSession().invalidate();
        return "redirect:/signin/admin";
    }

    // sign in nasabah
    @GetMapping("/signin/nasabah")
    public String loginNasabahPage(Model model) {
        model.addAttribute("nasabah", new Nasabah());
        return "signinnasabah";
    }

    @PostMapping("/signin/nasabah")
    public String loginNasabah(@RequestParam Integer id,
                               @RequestParam String password,
                               @RequestParam String pin,
                               HttpServletRequest req) {

        Nasabah n = nasabahService.findById(id);

        if (n != null && n.getPassword().equals(password) && n.getPin().equals(pin)) {
            req.getSession().setAttribute("nasabahSession", n);
            return "redirect:/homenasabah";
        }

        return "redirect:/signin/nasabah";
    }

    // logout nasabah
    @GetMapping("/nasabah/logout")
    public String logoutNasabah(HttpServletRequest req) {
        req.getSession().invalidate();
        return "redirect:/signin/nasabah";
    }


    // home nasabah
    @GetMapping("/homenasabah")
    public String homeNasabah(HttpServletRequest req, Model model) {

        Nasabah n = (Nasabah) req.getSession().getAttribute("nasabahSession");
        if (n == null) return "redirect:/signin/nasabah";

        Rekening rekening = rekeningService.getOrCreateRekening(n);

        model.addAttribute("rekening", rekening);
        model.addAttribute("saldo", rekening.getSaldo());
        model.addAttribute("jenisRekening", rekening.getJenisRekening());
        return "homenasabah";
    }

    // profil nasabah
    @GetMapping("/nasabah/profil")
    public String profilNasabah(HttpServletRequest req, Model model) {

        Nasabah n = (Nasabah) req.getSession().getAttribute("nasabahSession");
        if (n == null) return "redirect:/signin/nasabah";

        model.addAttribute("nasabah", n);
        return "profilnasabah";
    }

    @PostMapping("/nasabah/profil/update")
    public String updateProfilNasabah(@RequestParam String nama,
                                      @RequestParam String noHP,
                                      @RequestParam String alamat,
                                      HttpServletRequest req) {

        Nasabah session = (Nasabah) req.getSession().getAttribute("nasabahSession");
        if (session == null) return "redirect:/signin/nasabah";

        Nasabah n = nasabahService.findById(session.getId());

        n.setNama(nama);
        n.setNoHP(noHP);
        n.setAlamat(alamat);

        Nasabah updated = nasabahService.save(n);
        req.getSession().setAttribute("nasabahSession", updated);

        return "redirect:/nasabah/profil";
    }

    @PostMapping("/nasabah/profil/delete")
    public String deleteAkunNasabah(HttpServletRequest req) {

        Nasabah sessionNasabah = (Nasabah) req.getSession().getAttribute("nasabahSession");
        if (sessionNasabah == null) {
            return "redirect:/signin/nasabah";
        }

        Rekening rekening = rekeningService.getRekeningByNasabah(sessionNasabah);

        if (rekening != null) {

            transaksiService.deleteByRekening(rekening);

            if ("TABUNGAN".equalsIgnoreCase(rekening.getJenisRekening())) {
                tabunganService.deleteByNoRek(rekening.getNoRek());
            } else if ("GIRO".equalsIgnoreCase(rekening.getJenisRekening())) {
                giroService.deleteByNoRek(rekening.getNoRek());
            }

            rekeningService.delete(rekening);
        }

        nasabahService.deleteById(sessionNasabah.getId());

        req.getSession().invalidate();

        return "redirect:/signin/nasabah";
    }


    // ====================== SIGN UP NASABAH ======================
    @GetMapping("/signup/nasabah")
    public String signupNasabahPage(Model model) {
        model.addAttribute("nasabah", new Nasabah());
        return "signupnasabah";
    }

    @PostMapping("/signup/nasabah")
    public String signupNasabah(@ModelAttribute("nasabah") Nasabah nasabah,
                                @RequestParam(name = "jenis_rekening", defaultValue = "TABUNGAN") String jenisRek,
                                HttpServletRequest req) {

        Nasabah saved = nasabahService.save(nasabah);

        rekeningService.createRekeningForNasabah(saved, jenisRek);

        req.getSession().setAttribute("nasabahSession", saved);
        return "redirect:/homenasabah";
    }


}
