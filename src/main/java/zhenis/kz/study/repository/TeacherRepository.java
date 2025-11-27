package zhenis.kz.study.repository;


import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhenis.kz.study.entity.Teacher;

@Repository
@Transactional
public interface TeacherRepository extends JpaRepository<Teacher,Long> {
}
