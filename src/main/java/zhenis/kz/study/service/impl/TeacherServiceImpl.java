package zhenis.kz.study.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import zhenis.kz.study.dto.TeacherDto;
import zhenis.kz.study.entity.Course;
import zhenis.kz.study.entity.Teacher;
import zhenis.kz.study.mapper.TeacherMapper;
import zhenis.kz.study.repository.CoursesRepository;
import zhenis.kz.study.repository.TeacherRepository;
import zhenis.kz.study.service.TeacherService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final CoursesRepository courseRepository;
    private final TeacherMapper teacherMapper;



    @Override
    public TeacherDto create(TeacherDto dto) {
        Teacher teacher = teacherMapper.toEntity(dto);

        if (dto.getTaughtCourseIds() != null && !dto.getTaughtCourseIds().isEmpty()) {
            List<Course> courses = courseRepository.findAllById(dto.getTaughtCourseIds());
            for (Course c : courses) {
                c.setTeacher(teacher);
            }
            teacher.setTaughtCours(courses);
        }

        Teacher saved = teacherRepository.save(teacher);
        return teacherMapper.toDto(saved);
    }


    @Override
    public TeacherDto getById(Long id) {
        return teacherRepository.findById(id)
                .map(this.teacherMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
    }

    @Override
    public List<TeacherDto> getAll() {
        return teacherRepository.findAll().stream()
                .map(this.teacherMapper::toDto).toList();
    }

    @Override
    @Transactional
    public TeacherDto update(Long id, TeacherDto dto) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        teacher.setName(dto.getName() != null ? dto.getName() : teacher.getName());
        teacher.setSurname(dto.getSurname() != null ? dto.getSurname() : teacher.getSurname());
        teacher.setSpecialization(dto.getSpecialization() != null ? dto.getSpecialization() : teacher.getSpecialization());

        if (dto.getTaughtCourseIds() != null) {
            List<Course> courses = courseRepository.findAllById(dto.getTaughtCourseIds());
            teacher.setTaughtCours(courses);
        }


        Teacher saved = teacherRepository.save(teacher);
        return teacherMapper.toDto(saved);
    }


    @Override
    public boolean delete(Long id) {
if (teacherRepository.existsById(id)){
    teacherRepository.deleteById(id);
    return true;
}else return false;
    }
}