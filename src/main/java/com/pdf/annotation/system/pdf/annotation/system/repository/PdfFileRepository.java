package com.pdf.annotation.system.pdf.annotation.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pdf.annotation.system.pdf.annotation.system.model.PdfFile;

@Repository
public interface PdfFileRepository extends JpaRepository<PdfFile, Long> {
}
