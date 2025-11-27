package zhenis.kz.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import zhenis.kz.study.dto.StudentDto;
import zhenis.kz.study.entity.Course;
import zhenis.kz.study.entity.Student;

import java.util.Set;
import java.util.stream.Collectors;


@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "registeredCourseIds", source = "registeredCourses", qualifiedByName = "coursesToIds")
    StudentDto toDto(Student entity);

    @Mapping(target = "registeredCourses", ignore = true)
    Student toEntity(StudentDto dto);
    @Named("coursesToIds")
    public static Set<Long> coursesToIds(Set<Course> courses) {
        if (courses == null) {
            return Set.of();
        }
        return courses.stream()
                .map(Course::getId)
                .collect(Collectors.toSet());
    }

}