package com.pdf.annotation.system.pdf.annotation.system.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pdf.annotation.system.pdf.annotation.system.dto.AnnotationRequest;
import com.pdf.annotation.system.pdf.annotation.system.dto.AnnotationResponse;
import com.pdf.annotation.system.pdf.annotation.system.dto.FetchRequest;
import com.pdf.annotation.system.pdf.annotation.system.model.PdfAnnotation;
import com.pdf.annotation.system.pdf.annotation.system.service.PdfAnnotationService;

@RestController
@RequestMapping("/api/pdf-annotation-mappings")
public class PdfAnnotationController {

    private final PdfAnnotationService annotationService;

    public PdfAnnotationController(PdfAnnotationService annotationService) {
        this.annotationService = annotationService;
    }

    /**
     * Save multiple annotations for a PDF
     * POST /api/pdf-annotation-mappings/bulk?pdfId=1
     */
    @PostMapping("/bulk")
    public ResponseEntity<?> saveAnnotations(
            @RequestParam("pdfId") Long pdfId,
            @RequestBody List<AnnotationRequest> requests) {

        List<PdfAnnotation> saved = annotationService.saveAnnotations(pdfId, requests);
        List<AnnotationResponse> resp = saved.stream().map(a ->
                new AnnotationResponse(a.getId(), a.getProcessId(), a.getFormId(),
                        a.getFieldName(), a.getFieldHeader(), a.getFieldType(),
                        a.getPage(), a.getBbox(), a.getMetadata())
        ).collect(Collectors.toList());
        return ResponseEntity.ok(resp);
    }

    /**
     * Fetch annotations for given processId & formId in the sample format.
     * POST /app_admin/api/fetch-create-table/  <-- to mimic assignment endpoint, we'll add mapping there too
     */
    @PostMapping("/fetch")
    public ResponseEntity<?> fetch(@RequestBody FetchRequest req) {
        List<PdfAnnotation> list = annotationService.fetchAnnotations(req.getProcessId(), req.getFormId());
        List<AnnotationResponse> resp = list.stream().map(a ->
                new AnnotationResponse(a.getId(), a.getProcessId(), a.getFormId(),
                        a.getFieldName(), a.getFieldHeader(), a.getFieldType(),
                        a.getPage(), a.getBbox(), a.getMetadata())
        ).collect(Collectors.toList());
        return ResponseEntity.ok(resp);
    }
}

