package zhenis.kz.study.dto;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDto {
    private Long id;
    private String name;
    private String description;
    private int price;

    private Long teacherId;
    private Set<Long> studentIds;
}
