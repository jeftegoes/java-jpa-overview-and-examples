package com.example.responses;

import com.example.models.Student;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
public class SubjectResponse {
    private Integer id;
    private String name;
    private int hours;
    @JsonIgnore
    private int studentId;
    @JsonIgnore
    private StudentResponse student;
}
