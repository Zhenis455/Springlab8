package zhenis.kz.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import zhenis.kz.study.dto.TeacherDto;
import zhenis.kz.study.entity.Course;
import zhenis.kz.study.entity.Teacher;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    @Mapping(target = "taughtCourseIds", source = "taughtCours", qualifiedByName = "coursesToIds")
    TeacherDto toDto(Teacher entity);

    @Mapping(target = "taughtCours", ignore = true)
    Teacher toEntity(TeacherDto dto);

    @Named("coursesToIds")
    default List<Long> coursesToIds(List<Course> cours) {
        if (cours == null) {
            return List.of();
        }
        return cours.stream()
                .map(Course::getId)
                .toList();
    }
}