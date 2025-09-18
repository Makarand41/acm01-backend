package com.example.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173") // Allow React dev server to call backend
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @GetMapping
    public List<UploadedFile> listFiles() {
        return fileService.getAllFiles();
    }

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            UploadedFile uploadedFile = fileService.saveFile(file);
            return "File uploaded successfully: " + uploadedFile.getFileName();
        } catch (IOException e) {
            return "Failed to upload file: " + e.getMessage();
        }
    }
}
