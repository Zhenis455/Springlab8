package zhenis.kz.study.repository;


import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import zhenis.kz.study.entity.Student;
@Repository
@Transactional
public interface StudentRepository extends JpaRepository<Student,Long> {
}
