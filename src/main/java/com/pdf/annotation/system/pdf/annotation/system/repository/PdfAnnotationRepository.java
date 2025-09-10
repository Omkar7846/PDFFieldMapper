package com.pdf.annotation.system.pdf.annotation.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pdf.annotation.system.pdf.annotation.system.model.PdfAnnotation;

@Repository
public interface PdfAnnotationRepository extends JpaRepository<PdfAnnotation, Long> {
    List<PdfAnnotation> findByProcessIdAndFormId(Long processId, Long formId);
}
