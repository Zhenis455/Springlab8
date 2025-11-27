package zhenis.kz.study.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherDto {
    private Long id;
    private String name;
    private String surname;
    private String specialization;

    private List<Long> taughtCourseIds;
}
