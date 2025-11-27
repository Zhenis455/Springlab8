package zhenis.kz.study.service;




import zhenis.kz.study.dto.StudentDto;

import java.util.List;

public interface StudentService {
    StudentDto create(StudentDto dto);
    StudentDto getById(Long id);
    List<StudentDto> getAll();
    StudentDto update(Long id, StudentDto dto);
    boolean delete(Long id);


}
