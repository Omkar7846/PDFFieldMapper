package com.pdf.annotation.system.pdf.annotation.system.dto;


public class FetchRequest {
    private Long processId;
    private Long formId;

    public FetchRequest() {}
    public Long getProcessId() { return processId; }
    public void setProcessId(Long processId) { this.processId = processId; }
    public Long getFormId() { return formId; }
    public void setFormId(Long formId) { this.formId = formId; }
}
