package com.pdf.annotation.system.pdf.annotation.system.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pdf.annotation.system.pdf.annotation.system.dto.FetchRequest;
import com.pdf.annotation.system.pdf.annotation.system.model.PdfAnnotation;
import com.pdf.annotation.system.pdf.annotation.system.service.PdfAnnotationService;

@RestController
@RequestMapping("/app_admin/api")
public class AdminFetchController {
    private final PdfAnnotationService annotationService;
    public AdminFetchController(PdfAnnotationService annotationService) {
        this.annotationService = annotationService;
    }

    @PostMapping("/fetch-create-table/")
    public ResponseEntity<?> fetchCreateTable(@RequestBody FetchRequest req) {
        List<PdfAnnotation> list = annotationService.fetchAnnotations(req.getProcessId(), req.getFormId());
        // Build response in required sample format (lightweight)
        var resp = list.stream().map(a -> {
            var map = new java.util.HashMap<String, Object>();
            var annotation = new java.util.HashMap<String, Object>();
            // if bbox stored as array string "[x1,y1,x2,y2]" convert to normalized object as example
            try {
                com.fasterxml.jackson.databind.ObjectMapper om = new com.fasterxml.jackson.databind.ObjectMapper();
                int[] coords = om.readValue(a.getBbox(), int[].class);
                // For sample we'll return normalized bbox fractions (naive example)
                annotation.put("bbox", java.util.Map.of(
                        "x1", coords[0],
                        "y1", coords[1],
                        "x2", coords[2],
                        "y2", coords[3]
                ));
            } catch (Exception e) {
                annotation.put("bbox", a.getBbox());
            }
            annotation.put("page", a.getPage());
            annotation.put("field_id", a.getFieldId());
            annotation.put("field_name", a.getFieldName());
            annotation.put("field_header", a.getFieldHeader());
            annotation.put("process", a.getProcessId());
            annotation.put("form_id", a.getFormId());

            map.put("id", a.getId());
            map.put("annotation", annotation);
            map.put("table_name", "table_" + a.getProcessId() + "_qc");
            map.put("field_name", a.getFieldName());
            map.put("field_type", a.getFieldType());
            map.put("max_length", 0);
            map.put("relation_type", "");
            map.put("related_table_name", "");
            map.put("related_field", "");
            map.put("group", 1);
            map.put("field_header", a.getFieldHeader());
            map.put("placeholder", a.getFieldName());
            map.put("required", false);
            map.put("field_options", "[]");
            map.put("types", "text");
            map.put("validation_code", null);
            map.put("required_if", null);
            map.put("regex_ptn", null);
            map.put("form_id", a.getFormId());
            map.put("process_id", String.valueOf(a.getProcessId()));
            return map;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(resp);
    }
}
