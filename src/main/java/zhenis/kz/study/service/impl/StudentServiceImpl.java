package zhenis.kz.study.service.impl;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import zhenis.kz.study.dto.StudentDto;
import zhenis.kz.study.entity.Course;
import zhenis.kz.study.entity.Student;
import zhenis.kz.study.mapper.StudentMapper;
import zhenis.kz.study.repository.CoursesRepository;
import zhenis.kz.study.repository.StudentRepository;
import zhenis.kz.study.service.StudentService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CoursesRepository courseRepository;
    private final StudentMapper studentMapper;


    @Override
    public StudentDto create(StudentDto dto) {
        Student student = studentMapper.toEntity(dto);

        if (dto.getRegisteredCourseIds() != null && !dto.getRegisteredCourseIds().isEmpty()) {
            Set<Long> courseIds = dto.getRegisteredCourseIds();
            Set<Course> courses = new HashSet<>(courseRepository.findAllById(courseIds));

            student.setRegisteredCourses(courses);

            for (Course c : courses) {
                if (c.getStudents() == null) {
                    c.setStudents(new HashSet<>());
                }
                c.getStudents().add(student);
            }
        }

        Student saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }


    @Override
    public StudentDto getById(Long id) {
        return studentRepository.findById(id)
                .map(this.studentMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    @Override
    public List<StudentDto> getAll() {
        return studentRepository.findAll().stream()
                .map(this.studentMapper::toDto).toList();
    }

    @Override
    @Transactional
    public StudentDto update(Long id, StudentDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setName(dto.getName() != null ? dto.getName() : student.getName());
        student.setEmail(dto.getEmail() != null ? dto.getEmail() : student.getEmail());
        student.setStudentId(dto.getStudentId() != null ? dto.getStudentId() : student.getStudentId());

        if (dto.getRegisteredCourseIds() != null) {
            Set<Course> courses = new HashSet<>(courseRepository.findAllById(dto.getRegisteredCourseIds()));
            student.setRegisteredCourses(courses);
        }


        Student saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }


    @Override
    public boolean delete(Long id) {
        if (studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return true;
        }else return false;
    }
}