package com.example.demo;



import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UploadedFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String contentType;

    private long size;

    private LocalDateTime uploadTime;

    @Lob
    @Column(columnDefinition = "LONGBLOB") // use BLOB or LONGBLOB based on DB
    private byte[] fileData;
}