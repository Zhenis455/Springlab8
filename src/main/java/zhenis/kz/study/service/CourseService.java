package zhenis.kz.study.service;



import zhenis.kz.study.dto.CourseDto;

import java.util.List;

public interface CourseService {

    CourseDto create(CourseDto dto);

    CourseDto getById(Long id);

    List<CourseDto> getAll();

    CourseDto update(Long id, CourseDto dto);

    boolean delete(Long id);


}
