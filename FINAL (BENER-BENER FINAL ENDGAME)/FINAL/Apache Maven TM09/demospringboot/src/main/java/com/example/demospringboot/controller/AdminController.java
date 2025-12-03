package com.example.demospringboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demospringboot.entity.Admin;
import com.example.demospringboot.entity.Rekening;
import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.service.AdminService;
import com.example.demospringboot.service.RekeningService;
import com.example.demospringboot.service.TransaksiService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private RekeningService rekeningService;
    @Autowired
    private TransaksiService transaksiService;

    private Admin getLoggedAdmin(HttpServletRequest req) {
        return (Admin) req.getSession().getAttribute("adminSession");
    }

    // dashboard
    @GetMapping("/home")
    public String homeAdmin(@RequestParam(value = "keyword", required = false) String keyword,
                            Model model,
                            HttpServletRequest req) {
        Admin admin = (Admin) req.getSession().getAttribute("adminSession");
        if (admin == null) {
        return "redirect:/signin/admin";
        }

        List<Rekening> daftarRekening = rekeningService.searchRekening(keyword);
        model.addAttribute("admin", admin);
        model.addAttribute("rekeningList", daftarRekening);
        model.addAttribute("keyword", (keyword == null) ? "" : keyword);
        return "homeadmin";
    }

    // riwayat
    @GetMapping("/riwayat/{noRek}")
    public String lihatRiwayat(@PathVariable Long noRek,
                                Model model,
                                HttpServletRequest req) {
        Admin admin = getLoggedAdmin(req);
            if (admin == null) return "redirect:/signin/admin";
        Rekening rekening = rekeningService.getRekeningByNoRek(noRek);
            if (rekening == null) return "redirect:/admin/home";
        List<Transaksi> list = transaksiService.getByRekening(rekening);
        model.addAttribute("rekening", rekening);
        model.addAttribute("transaksiList", list);
        model.addAttribute("modeAdmin", true);
        return "riwayat";
    }

    // hapus rekening
    @PostMapping("/rekening/delete/{noRek}")
    public String deleteRekening(
            @PathVariable Long noRek,
            RedirectAttributes redirect,
            HttpServletRequest req) {

        Admin admin = getLoggedAdmin(req);
        if (admin == null) return "redirect:/signin/admin";
        Rekening r = rekeningService.getRekeningByNoRek(noRek);
        if (r == null) {
            redirect.addFlashAttribute("message", "Rekening tidak ditemukan.");
            return "redirect:/admin/home";
        }

        transaksiService.deleteByRekening(r);
        rekeningService.delete(r);

        redirect.addFlashAttribute("message", "Rekening berhasil dihapus.");
        return "redirect:/admin/home";
    }

    // profil admin
    @GetMapping("/profil")
    public String profilAdmin(HttpServletRequest req, Model model) {
        Admin admin = getLoggedAdmin(req);
            if (admin == null) return "redirect:/signin/admin";
        model.addAttribute("admin", admin);
        return "profiladmin";
    }

    @PostMapping("/profil/update")
    public String updateProfilAdmin(@RequestParam String email,
                                    HttpServletRequest req) {

        Admin admin = getLoggedAdmin(req);
        if (admin == null) return "redirect:/signin/admin";
        admin.setEmail(email);
        Admin updated = adminService.save(admin);
        req.getSession().setAttribute("adminSession", updated);
        return "redirect:/admin/profil";
    }
}
