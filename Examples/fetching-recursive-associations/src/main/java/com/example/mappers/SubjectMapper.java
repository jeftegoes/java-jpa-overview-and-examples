package com.example.mappers;

import com.example.models.Subject;
import com.example.responses.SubjectResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SubjectMapper {
    @Mapping(target = "student", ignore = true)
    SubjectResponse toSubjectResponse(Subject subject);
}
