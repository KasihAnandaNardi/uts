package com.kasih.peminjaman_service.dto;

public class PeminjamanDTO {
    public Long kodeTransaksi;
    public String nasabah;
    public Double jumlahPinjaman;
    public Double bunga;
    public Integer lamaPinjaman;
    public Double angsuranPerbulan;
    public Double totalPinjaman;

    public void hitungPeminjaman() {
        if (jumlahPinjaman != null && lamaPinjaman != null && lamaPinjaman > 0) {
            bunga = 0.10 * jumlahPinjaman;
            angsuranPerbulan = bunga + (jumlahPinjaman / lamaPinjaman);
            totalPinjaman = angsuranPerbulan * lamaPinjaman;
        } else {
            bunga = 0.0;
            angsuranPerbulan = 0.0;
            totalPinjaman = 0.0;
        }
    }
}
