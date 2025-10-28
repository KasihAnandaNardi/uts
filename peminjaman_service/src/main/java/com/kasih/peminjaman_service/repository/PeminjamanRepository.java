package com.kasih.peminjaman_service.repository;

import com.kasih.peminjaman_service.model.Peminjaman;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeminjamanRepository extends JpaRepository<Peminjaman, Long> {
}
