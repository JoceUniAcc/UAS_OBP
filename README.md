Core Banking & Account Management System

Aplikasi sistem informasi perbankan berbasis web yang dikembangkan menggunakan Java Spring Boot. Sistem ini dirancang untuk mendemonstrasikan prinsip Pemrograman Berorientasi Objek (OOP) serta arsitektur perangkat lunak modular (*Controller-Service-Repository-Entity*).

Fitur Utama
- Manajemen Akun & Autentikasi: Modul login dan pemisahan hak akses antara Admin dan Nasabah.
- Pengelolaan Rekening: Administrasi jenis rekening fleksibel yang mendukung pembukaan Tabungan dan Giro.
- Pencatatan Transaksi: Pencatatan dan monitoring mutasi saldo, setoran, penarikan, serta riwayat transaksi nasabah.

Arsitektur & Teknologi
- Bahasa Pemrograman: Java
- Framework Utama: Spring Boot
- Dependency Management: Apache Maven
- Pola Desain: Model-View-Controller (MVC) / 3-Tier Layered Architecture:
  - `entity/`: Pemodelan struktur basis data (Admin, Nasabah, Rekening, Tabungan, Giro, Transaksi)
  - `repository/`: Layer abstraksi akses data (Spring Data JPA)
  - `service/`: Penanganan logika bisnis transaksi perbankan
  - `controller/`: REST API / HTTP endpoint handler

Cara Menjalankan
1. Clone repositori ini:
   ```bash
   git clone [https://github.com/jocelynaustinlaurensia/bank-management-system-springboot.git](https://github.com/jocelynaustinlaurensia/bank-management-system-springboot.git)
