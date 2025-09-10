package com.pdf.annotation.system.pdf.annotation.system.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pdf.annotation.system.pdf.annotation.system.dto.AnnotationRequest;
import com.pdf.annotation.system.pdf.annotation.system.exception.ResourceNotFoundException;
import com.pdf.annotation.system.pdf.annotation.system.model.PdfAnnotation;
import com.pdf.annotation.system.pdf.annotation.system.model.PdfFile;
import com.pdf.annotation.system.pdf.annotation.system.repository.PdfAnnotationRepository;
import com.pdf.annotation.system.pdf.annotation.system.repository.PdfFileRepository;

@Service
public class PdfAnnotationService {

    private final PdfAnnotationRepository annotationRepository;
    private final PdfFileRepository pdfFileRepository;
    private final ObjectMapper objectMapper;

    public PdfAnnotationService(PdfAnnotationRepository annotationRepository,
                                PdfFileRepository pdfFileRepository,
                                ObjectMapper objectMapper) {
        this.annotationRepository = annotationRepository;
        this.pdfFileRepository = pdfFileRepository;
        this.objectMapper = objectMapper;
    }

    public List<PdfAnnotation> saveAnnotations(Long pdfId, List<AnnotationRequest> requests) {
        PdfFile pdfFile = pdfFileRepository.findById(pdfId)
                .orElseThrow(() -> new ResourceNotFoundException("PDF not found"));

        List<PdfAnnotation> annotations = requests.stream().map(req -> {
            PdfAnnotation ann = new PdfAnnotation();
            ann.setPdfFile(pdfFile);
            ann.setProcessId(req.getProcess());
            ann.setFormId(req.getFormId());
            ann.setFieldId(req.getFieldId());
            ann.setFieldName(req.getFieldName());
            ann.setFieldHeader(req.getFieldHeader());
            ann.setFieldType(req.getFieldType());
            ann.setPage(req.getPage());
            ann.setScale(req.getScale());

            try {
                ann.setBbox(objectMapper.writeValueAsString(req.getBbox()));
                ann.setMetadata(objectMapper.writeValueAsString(req.getMetadata()));
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Error serializing annotation fields", e);
            }
            return ann;
        }).collect(Collectors.toList());

        return annotationRepository.saveAll(annotations);
    }

    public List<PdfAnnotation> fetchAnnotations(Long processId, Long formId) {
        return annotationRepository.findByProcessIdAndFormId(processId, formId);
    }
}

