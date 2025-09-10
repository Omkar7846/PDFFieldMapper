package com.pdf.annotation.system.pdf.annotation.system.util;


import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

public class PdfToImageConverter {

    private static final String OUTPUT_DIR = "uploads/pdf_pages/";

    public static List<String> convertPdfToImages(File pdfFile, String prefix) throws IOException {
        List<String> imagePaths = new ArrayList<>();

        File outputDir = new File(OUTPUT_DIR);
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        try (PDDocument document = PDDocument.load(pdfFile)) {
            PDFRenderer renderer = new PDFRenderer(document);

            for (int page = 0; page < document.getNumberOfPages(); page++) {
                BufferedImage bim = renderer.renderImageWithDPI(page, 150); // 150 DPI
                String imagePath = OUTPUT_DIR + prefix + "_page_" + (page + 1) + ".png";
                ImageIO.write(bim, "png", new File(imagePath));
                imagePaths.add(imagePath);
            }
        }

        return imagePaths;
    }
}
