package zhenis.kz.study.service;



import zhenis.kz.study.dto.TeacherDto;

import java.util.List;

public interface TeacherService {

    TeacherDto create(TeacherDto dto);
    TeacherDto getById(Long id);
    List<TeacherDto> getAll();
    TeacherDto update(Long id, TeacherDto dto);
    boolean delete(Long id);


}
