package com.pdf.annotation.system.pdf.annotation.system.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping("/pdf/upload-page")
    public String uploadPage() { return "upload"; }

    @GetMapping("/pdf/mapping-page")
    public String mappingPage() { return "mapping"; }

    @GetMapping("/pdf/executive-page")
    public String executivePage() { return "executive"; }
}
