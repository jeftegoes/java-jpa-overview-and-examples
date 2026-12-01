package com.example.responses;

import com.example.models.Student;
import lombok.Data;

@Data
public class SubjectResponse {
    private Integer id;
    private String name;
    private int hours;
    private int studentId;
    private StudentResponse student;
}
