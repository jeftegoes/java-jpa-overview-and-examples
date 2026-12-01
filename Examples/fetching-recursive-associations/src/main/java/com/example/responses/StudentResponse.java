package com.example.responses;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class StudentResponse {
    private int id;
    private String name;
    private List<SubjectResponse> subjects = new ArrayList<>();
}
