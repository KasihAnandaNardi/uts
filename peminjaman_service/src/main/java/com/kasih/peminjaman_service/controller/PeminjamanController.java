package com.kasih.peminjaman_service.controller;

import com.kasih.peminjaman_service.dto.PeminjamanDTO;
import com.kasih.peminjaman_service.model.Peminjaman;
import com.kasih.peminjaman_service.service.PeminjamanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peminjaman")
public class PeminjamanController {

    @Autowired
    private PeminjamanService PeminjamanService;

    @GetMapping
    public List<Peminjaman> getAllPeminjaman() {
        return PeminjamanService.getAllPeminjaman();
    }

    @GetMapping("/{id}")
    public Peminjaman getPeminjamanById(@PathVariable Long id) {
        return PeminjamanService.getPeminjamanById(id);
    }

    @PostMapping
    public Peminjaman createPeminjaman(@RequestBody PeminjamanDTO dto) {
        return PeminjamanService.createPeminjaman(dto);
    }

    @PutMapping("/{id}")
    public Peminjaman updatePeminjaman(@PathVariable Long id, @RequestBody PeminjamanDTO dto) {
        return PeminjamanService.updatePeminjaman(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletePeminjaman(@PathVariable Long id) {
        PeminjamanService.deletePeminjaman(id);
    }
}
