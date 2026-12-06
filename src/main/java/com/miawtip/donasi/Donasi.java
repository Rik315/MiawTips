package com.miawtip.donasi;

public class Donasi {
    private String namaPengirim;
    private double nominal;
    private String pesan;
    private String metodePembayaran;

    public String getNamaPengirim() {
        return namaPengirim;
    }

    public void setNamaPengirim(String namaPengirim) {
        if (namaPengirim == null || namaPengirim.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama Pengirim Wajib Diisi! ");
        }
        this.namaPengirim = namaPengirim;
    }

    public double getNominal() {
        return nominal;
    }

    public void setNominal(double nominal) {
        if (nominal <= 0) {
            throw new IllegalArgumentException("Nominal Donasi harus lebih dari 0! ");
        }
        this.nominal = nominal;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public void setMetodePembayaran(String metodePembayaran) {
        if (metodePembayaran == null || metodePembayaran.trim().isEmpty()) {
            throw new IllegalArgumentException("Metode Pembayaran wajib di pilih!");
        }
        this.metodePembayaran = metodePembayaran;
    }

    public String getPesan() {
        return pesan;
    }

    public void setPesan(String pesan) {
        this.pesan = (pesan == null) ? "" : pesan;
    }
}