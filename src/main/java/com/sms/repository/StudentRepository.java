package com.sms.repository;
import com.sms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByFullNameContainingIgnoreCaseOrRollNumberContainingIgnoreCaseOrderByRollNumber(String name, String roll);
    List<Student> findTop5ByOrderByIdDesc();
    boolean existsByRollNumberIgnoreCaseAndIdNot(String roll, Long id);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
}
