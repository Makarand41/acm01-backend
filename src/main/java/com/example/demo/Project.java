package com.example.demo;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Project {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String title;
 private String uniqueId;
 private String ces;
 private String peValue;
 private String wbs;
 
 
 
 
 
}
