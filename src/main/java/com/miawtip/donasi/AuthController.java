package com.miawtip.donasi;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.net.URI;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@RestController
public class AuthController {

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestParam String nama_lengkap,
            @RequestParam String username,
            @RequestParam String email,
            @RequestParam String password) {
        try {
            User u = new User();
            u.setNamaLengkap(nama_lengkap);
            u.setUsername(username);
            u.setEmail(email);
            u.setPassword(password);

            String sql = "INSERT INTO users (nama, username, email, password) VALUES (?, ?, ?, ?)";
            try (Connection conn = KoneksiDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, u.getNamaLengkap());
                ps.setString(2, u.getUsername());
                ps.setString(3, u.getEmail());
                ps.setString(4, u.getPassword());
                ps.executeUpdate();
            }

            return ResponseEntity.status(302)
                    .location(URI.create("/Login.html"))
                    .build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Gagal daftar: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {
        try {
            String sql = "SELECT id_user, nama, username FROM users WHERE email = ? AND password = ?";
            try (Connection conn = KoneksiDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, email);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        session.setAttribute("userLogin", rs.getString("nama"));
                        session.setAttribute("userId", rs.getInt("id_user"));
                        // Simpan tiket login di session
                        session.setAttribute("userLogin", rs.getString("nama"));
                        return ResponseEntity.status(302)
                                .location(URI.create("/Donasi.html"))
                                .build();
                    }
                }
            }
            return ResponseEntity.badRequest().body("Email atau password salah!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Gagal login: " + e.getMessage());
        }
    }

    @GetMapping("/cek-login")
    public ResponseEntity<String> cekLogin(HttpSession session) {
        Object user = session.getAttribute("userLogin");
        if (user == null) {
            return ResponseEntity.status(401).body("Belum login");
        }
        return ResponseEntity.ok(user.toString());
    }

    @GetMapping("/logout")
    public ResponseEntity<String> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.status(302)
                .location(URI.create("/Login.html"))
                .build();
    }
}