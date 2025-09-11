package com.pdf.annotation.system.pdf.annotation.system;

import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class Test {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\LENOVO\\Downloads\\pdfdata.pdf"; 
        String pdfText = "";
        try (PDDocument document = PDDocument.load(new File(filePath))) {
            if (!document.isEncrypted()) {
                PDFTextStripper pdfStripper = new PDFTextStripper();
                pdfText = pdfStripper.getText(document);
                System.out.println("Extracted Text:\n" + pdfText);
            } else {
                System.out.println("PDF is encrypted and cannot be read directly.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

