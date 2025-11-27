package zhenis.kz.study.dto;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDto {
    private Long id;
    private String name;
    private String studentId;
    private String email;
    private Set<Long> registeredCourseIds;
}
