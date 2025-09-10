package com.pdf.annotation.system.pdf.annotation.system.dto;

import java.util.Objects;

public class AnnotationResponse {

    private Long id;
    private Long processId;
    private Long formId;
    private String fieldName;
    private String fieldHeader;
    private String fieldType;
    private Integer page;
    private String bbox;      // stored as JSON string (e.g. "[100,200,300,400]")
    private String metadata;  // stored as JSON string (e.g. {"required":true})

    public AnnotationResponse() {
    }

    public AnnotationResponse(Long id, Long processId, Long formId,
                              String fieldName, String fieldHeader, String fieldType,
                              Integer page, String bbox, String metadata) {
        this.id = id;
        this.processId = processId;
        this.formId = formId;
        this.fieldName = fieldName;
        this.fieldHeader = fieldHeader;
        this.fieldType = fieldType;
        this.page = page;
        this.bbox = bbox;
        this.metadata = metadata;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getProcessId() {
        return processId;
    }
    public void setProcessId(Long processId) {
        this.processId = processId;
    }

    public Long getFormId() {
        return formId;
    }
    public void setFormId(Long formId) {
        this.formId = formId;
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

    public String getBbox() {
        return bbox;
    }
    public void setBbox(String bbox) {
        this.bbox = bbox;
    }

    public String getMetadata() {
        return metadata;
    }
    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AnnotationResponse)) return false;
        AnnotationResponse that = (AnnotationResponse) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(processId, that.processId) &&
                Objects.equals(formId, that.formId) &&
                Objects.equals(fieldName, that.fieldName) &&
                Objects.equals(fieldHeader, that.fieldHeader) &&
                Objects.equals(fieldType, that.fieldType) &&
                Objects.equals(page, that.page) &&
                Objects.equals(bbox, that.bbox) &&
                Objects.equals(metadata, that.metadata);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, processId, formId, fieldName, fieldHeader, fieldType, page, bbox, metadata);
    }

    @Override
    public String toString() {
        return "AnnotationResponse{" +
                "id=" + id +
                ", processId=" + processId +
                ", formId=" + formId +
                ", fieldName='" + fieldName + '\'' +
                ", fieldHeader='" + fieldHeader + '\'' +
                ", fieldType='" + fieldType + '\'' +
                ", page=" + page +
                ", bbox='" + bbox + '\'' +
                ", metadata='" + metadata + '\'' +
                '}';
    }
}
