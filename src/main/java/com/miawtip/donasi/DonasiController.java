package com.miawtip.donasi;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class DonasiController {

    @PostMapping("/kirim-donasi")
    public ResponseEntity<String> terimaDonasi(
            @RequestParam String supporter,
            @RequestParam double amount,
            @RequestParam(required = false) String message,
            @RequestParam(required = false) String payment,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return ResponseEntity.status(302)
                    .location(URI.create("/Login.html"))
                    .build();
        }

        try {
            Donasi d = new Donasi();
            d.setNamaPengirim(supporter);
            d.setNominal(amount);
            d.setPesan(message);
            d.setMetodePembayaran(payment);

            String sql = "INSERT INTO donasi (nama_pengirim, nominal, pesan, metode_pembayaran, id_user) VALUES (?, ?, ?, ?, ?)";
            try (Connection conn = KoneksiDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, d.getNamaPengirim());
                ps.setDouble(2, d.getNominal());
                ps.setString(3, d.getPesan());
                ps.setString(4, d.getMetodePembayaran());
                ps.setInt(5, userId);
                ps.executeUpdate();
            }

            String namaAman = URLEncoder.encode(d.getNamaPengirim(), StandardCharsets.UTF_8);
            String urlTujuan = "/ProsesBerhasil.html?amount=" + (long) d.getNominal() + "&supporter=" + namaAman;

            return ResponseEntity.status(302)
                    .location(URI.create(urlTujuan))
                    .build();

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Gagal memproses donasi: " + e.getMessage());
        }
    }

    @GetMapping("/api/riwayat")
    public ResponseEntity<?> ambilRiwayat(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return ResponseEntity.status(401).body("Belum login");
        }

        List<Object> daftar = new ArrayList<>();
        String sql = "SELECT nama_pengirim, pesan, metode_pembayaran, tanggal, nominal FROM donasi WHERE id_user = ? ORDER BY id_donasi DESC";

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>();
                    row.put("supporter", rs.getString("nama_pengirim"));
                    row.put("pesan", rs.getString("pesan"));
                    row.put("metode", rs.getString("metode_pembayaran"));
                    row.put("tanggal", rs.getString("tanggal"));
                    row.put("nominal", rs.getDouble("nominal"));
                    daftar.add(row);
                }
            }
            return ResponseEntity.ok(daftar);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Gagal mengambil riwayat: " + e.getMessage());
        }
    }
}