package com.example.mappers;

import com.example.models.Student;
import com.example.responses.StudentResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = SubjectMapper.class)
public interface StudentMapper {
    StudentResponse toStudentResponse(Student student);
}
