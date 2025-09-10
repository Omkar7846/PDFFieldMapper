package com.pdf.annotation.system.pdf.annotation.system.dto;

import java.util.List;
import java.util.Map;

/**
 * DTO for incoming annotation mapping request.
 */
public class AnnotationRequest {

    private Long process;
    private Long formId;
    private Long fieldId;
    private String fieldName;
    private String fieldHeader;
    private String fieldType;
    private Integer page;
    private Double scale;
    private List<Integer> bbox; // [x1, y1, x2, y2]
    private Map<String, Object> metadata;

    public AnnotationRequest() {}

    // --- Getters and Setters ---
    public Long getProcess() {
        return process;
    }
    public void setProcess(Long process) {
        this.process = process;
    }

    public Long getFormId() {
        return formId;
    }
    public void setFormId(Long formId) {
        this.formId = formId;
    }

    public Long getFieldId() {
        return fieldId;
    }
    public void setFieldId(Long fieldId) {
        this.fieldId = fieldId;
    }

    public String getFieldName() {
        return fieldName;
    }
    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldHeader() {
        return fieldHeader;
    }
    public void setFieldHeader(String fieldHeader) {
        this.fieldHeader = fieldHeader;
    }

    public String getFieldType() {
        return fieldType;
    }
    public void setFieldType(String fieldType) {
        this.fieldType = fieldType;
    }

    public Integer getPage() {
        return page;
    }
    public void setPage(Integer page) {
        this.page = page;
    }

    public Double getScale() {
        return scale;
    }
    public void setScale(Double scale) {
        this.scale = scale;
    }

    public List<Integer> getBbox() {
        return bbox;
    }
    public void setBbox(List<Integer> bbox) {
        this.bbox = bbox;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }
    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }
}
