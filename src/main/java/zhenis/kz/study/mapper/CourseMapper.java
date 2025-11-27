package zhenis.kz.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import zhenis.kz.study.dto.CourseDto;
import zhenis.kz.study.entity.Course;
import zhenis.kz.study.entity.Student;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "teacherId", source = "teacher.id")
    @Mapping(target = "studentIds", source = "students", qualifiedByName = "studentsToIds")
    CourseDto toDto(Course entity);

    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "students", ignore = true)
    Course toEntity(CourseDto dto);

    @Named("studentsToIds")
    default Set<Long> studentsToIds(Set<Student> students) {
        if (students == null) return Set.of();
        return students.stream()
                .map(Student::getId)
                .collect(Collectors.toSet());
    }

}