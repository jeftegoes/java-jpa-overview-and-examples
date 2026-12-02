# 1. Fetching recursive associations

## 1.1. Avoiding recursive DTO mappings

- Bidirectional JPA relationships can create cycles when mapping entities to response DTOs.
- For example, mapping `Student` to its subjects and then each `Subject` back to its student can recurse indefinitely
  and cause a `StackOverflowError`.

- **Keep response DTOs acyclic:** Include the subjects in `StudentResponse`, but do not include the parent `Student` (or
  its `studentId`, when that field should not be exposed) in `SubjectResponse`.
- If a response needs a back-reference, represent it with a simple identifier rather than nesting the full parent DTO.
  This keeps mapper traversal finite and prevents recursive JSON output.

## 1.2. Map nested associations safely with MapStruct

- Register the mapper for nested subjects on `StudentMapper` so MapStruct uses it when mapping the `Student.subjects`
  collection:
  ```java
  @Mapper(componentModel = "spring", uses = SubjectMapper.class)
  public interface StudentMapper {
      StudentResponse toStudentResponse(Student student);
  }
  ```
- In `SubjectMapper`, explicitly ignore the `student` back-reference. Otherwise, mapping a subject's student would start
  the same mapping cycle again:
  ```java
  @Mapper(componentModel = "spring")
  public interface SubjectMapper {
      @Mapping(target = "student", ignore = true)
      SubjectResponse toSubjectResponse(Subject subject);
  }
  ```
- The important pieces are `uses = SubjectMapper.class`, which delegates each nested subject mapping, and
  `@Mapping(target = "student", ignore = true)`, which stops the reverse association from recursing.
- Add `@Mapping`'s import from `org.mapstruct.Mapping`. If `student` or `studentId` should also be omitted from JSON,
  annotate those response fields with `@JsonIgnore`.
