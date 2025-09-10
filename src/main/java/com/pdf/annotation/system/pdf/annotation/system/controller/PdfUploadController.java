package com.pdf.annotation.system.pdf.annotation.system.controller;

import com.pdf.annotation.system.pdf.annotation.system.model.PdfFile;
import com.pdf.annotation.system.pdf.annotation.system.service.PdfUploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/pdf")
public class PdfUploadController {

    @Autowired
    private PdfUploadService pdfUploadService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadPdf(
            @RequestParam("file") MultipartFile file,
            @RequestParam("processId") Long processId,
            @RequestParam("formId") Long formId) {
        try {
            PdfFile savedFile = pdfUploadService.savePdf(file, processId, formId);
            return ResponseEntity.ok().body(savedFile);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error uploading PDF: " + e.getMessage());
        }
    }
}
