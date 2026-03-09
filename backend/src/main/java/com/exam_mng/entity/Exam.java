package com.exam_mng.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long examId;

    private String subjectName;
    private String examDate;
    private int examDuration;
    private int maxMarks;
    private int passingMarks;
    private String examStatus;
    private LocalDateTime createdDate;

    @PrePersist
    public void setDate(){
        createdDate = LocalDateTime.now();
    }

    // getters setters
}