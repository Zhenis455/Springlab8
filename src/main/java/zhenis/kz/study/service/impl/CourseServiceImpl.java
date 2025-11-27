package zhenis.kz.study.service.impl;



import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import zhenis.kz.study.dto.CourseDto;
import zhenis.kz.study.entity.Course;
import zhenis.kz.study.entity.Student;
import zhenis.kz.study.entity.Teacher;
import zhenis.kz.study.mapper.CourseMapper;
import zhenis.kz.study.repository.CoursesRepository;
import zhenis.kz.study.repository.StudentRepository;
import zhenis.kz.study.repository.TeacherRepository;
import zhenis.kz.study.service.CourseService;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CoursesRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;
    private final CourseMapper courseMapper;


    @Transactional
    @Override
    public CourseDto create(CourseDto dto) {
        Course course = courseMapper.toEntity(dto);

        if (dto.getTeacherId() != null) {
            Teacher teacher = teacherRepository.findById(dto.getTeacherId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found"));
            course.setTeacher(teacher);
        }

        if (dto.getStudentIds() != null && !dto.getStudentIds().isEmpty()) {
            Set<Student> students = new HashSet<>(studentRepository.findAllById(dto.getStudentIds()));
            course.setStudents(students);
        }

        Course saved = courseRepository.save(course);
        return courseMapper.toDto(saved);
    }


    @Transactional
    @Override
    public CourseDto getById(Long id) {
        return courseRepository.findById(id)
                .map(this.courseMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @Override
    public List<CourseDto> getAll() {
        return courseRepository.findAll().stream()
                .map(this.courseMapper::toDto)
                .toList();
    }

    @Transactional
    @Override
    public CourseDto update(Long id, CourseDto dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setPrice(dto.getPrice());

        if (dto.getTeacherId() != null) {
            Teacher teacher = teacherRepository.findById(dto.getTeacherId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found"));
            course.setTeacher(teacher);
        }

        if (dto.getStudentIds() != null) {
            Set<Student> students = new HashSet<>(studentRepository.findAllById(dto.getStudentIds()));
            course.setStudents(students);
        }

        Course saved = courseRepository.save(course);
        return courseMapper.toDto(saved);
    }



    @Override
    public boolean delete(Long id) {
        if (courseRepository.existsById(id)){
            courseRepository.deleteById(id);
            return true;
        }
        else return false;
    }
}