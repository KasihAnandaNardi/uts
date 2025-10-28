package com.kasih.peminjaman_service.service;
import com.kasih.peminjaman_service.dto.PeminjamanDTO;
import com.kasih.peminjaman_service.model.Peminjaman;
import com.kasih.peminjaman_service.repository.PeminjamanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeminjamanService {
    private final PeminjamanRepository repository;

    public PeminjamanService(PeminjamanRepository repository) {
        this.repository = repository;
    }

    public List<Peminjaman> getAllPeminjaman() {
        return repository.findAll();
    }

    public Peminjaman getPeminjamanById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Peminjaman createPeminjaman(PeminjamanDTO dto) {
        dto.hitungPeminjaman();
        Peminjaman t = new Peminjaman();
        t.setNasabah(dto.nasabah);
        t.setJumlahPinjaman(dto.jumlahPinjaman);
        t.setBunga(dto.bunga);
        t.setLamaPinjaman(dto.lamaPinjaman);
        t.setAngsuranPerbulan(dto.angsuranPerbulan);
        t.setTotalPinjaman(dto.totalPinjaman);
        return repository.save(t);
    }

    public Peminjaman updatePeminjaman(Long id, PeminjamanDTO dto) {
        Peminjaman t = repository.findById(id).orElse(null);
        if (t != null) {
            dto.hitungPeminjaman();
            t.setNasabah(dto.nasabah);
            t.setJumlahPinjaman(dto.jumlahPinjaman);
            t.setBunga(dto.bunga);
            t.setLamaPinjaman(dto.lamaPinjaman);
            t.setAngsuranPerbulan(dto.angsuranPerbulan);
            t.setTotalPinjaman(dto.totalPinjaman);
            repository.save(t);
        }
        return t;
    }

    public void deletePeminjaman(Long id) {
        repository.deleteById(id);
    }
}
