package com.miawtip.donasi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;

@RestController
public class DonasiController {

    @PostMapping("/kirim-donasi")
    public ResponseEntity<String> terimaDonasi(
            @RequestParam String supporter,
            @RequestParam double amount,
            @RequestParam(required = false) String message,
            @RequestParam(required = false) String payment) {

        try {
            Donasi d = new Donasi();
            d.setNamaPengirim(supporter);
            d.setNominal(amount);
            d.setMetodePembayaran(payment);
            d.setPesan(message);
            

            String sql = "INSERT INTO donasi (nama_pengirim, nominal, pesan, metode_pembayaran) VALUES (?, ?, ?, ?)";
            try (Connection conn = KoneksiDB.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, d.getNamaPengirim());
                ps.setDouble(2, d.getNominal());
                ps.setString(3, d.getPesan());
                ps.setString(4, d.getMetodePembayaran());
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
}