package com.example.demo;


import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FileService {

    private final UploadedFileRepository fileRepository;

    public FileService(UploadedFileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    public UploadedFile saveFile(MultipartFile file) throws IOException {
        UploadedFile uploadedFile = UploadedFile.builder()
                .fileName(file.getOriginalFilename())
                .contentType(file.getContentType())
                .size(file.getSize())
                .uploadTime(LocalDateTime.now())
                .fileData(file.getBytes()) // store file content as byte[]
                .build();

        return fileRepository.save(uploadedFile);
    }
    
    public List<UploadedFile> getAllFiles() {
        return fileRepository.findAll();
    }

}
