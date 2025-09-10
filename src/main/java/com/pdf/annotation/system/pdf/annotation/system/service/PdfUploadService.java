package com.pdf.annotation.system.pdf.annotation.system.service;

import com.pdf.annotation.system.pdf.annotation.system.model.PdfFile;
import com.pdf.annotation.system.pdf.annotation.system.repository.PdfFileRepository;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PdfUploadService {

    private final PdfFileRepository pdfFileRepository;
    private final Path rootUploadDir;

    public PdfUploadService(PdfFileRepository pdfFileRepository,
                            @Value("${app.upload.dir}") String uploadDir) {
        this.pdfFileRepository = pdfFileRepository;
        this.rootUploadDir = Paths.get(uploadDir).toAbsolutePath();
        try {
            Files.createDirectories(rootUploadDir);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory", e);
        }
    }

    public PdfFile savePdf(MultipartFile file, Long processId, Long formId) throws IOException {
        if (file.isEmpty()) throw new IOException("Empty file");

        // Create unique folder for this PDF
        String uniqueFolder = UUID.randomUUID().toString();
        Path pdfDir = rootUploadDir.resolve(uniqueFolder);
        Files.createDirectories(pdfDir);

        // Save original PDF
        Path pdfPath = pdfDir.resolve(file.getOriginalFilename());
        Files.copy(file.getInputStream(), pdfPath, StandardCopyOption.REPLACE_EXISTING);

        // Save DB record
        PdfFile pdfFile = new PdfFile();
        pdfFile.setFileName(file.getOriginalFilename());
        pdfFile.setFilePath(pdfDir.toString());
        pdfFile.setProcessId(processId);
        pdfFile.setFormId(formId);

        // Convert PDF pages to images
        List<String> imagePaths = convertPdfToImages(pdfPath.toFile(), pdfDir);
        pdfFile.setImagePaths(imagePaths);

        return pdfFileRepository.save(pdfFile);
    }

    private List<String> convertPdfToImages(File pdfFile, Path destDir) {
        List<String> imagePaths = new ArrayList<>();
        try (PDDocument document = PDDocument.load(pdfFile)) {
            PDFRenderer renderer = new PDFRenderer(document);
            for (int i = 0; i < document.getNumberOfPages(); i++) {
                BufferedImage bim = renderer.renderImageWithDPI(i, 150); // 150 DPI
                String imageName = "page_" + (i + 1) + ".png";
                File outFile = destDir.resolve(imageName).toFile();
                ImageIO.write(bim, "PNG", outFile);
                imagePaths.add(outFile.getAbsolutePath());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return imagePaths;
    }
}
