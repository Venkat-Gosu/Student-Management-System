package com.sms.repository;
import com.sms.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    boolean existsByCodeIgnoreCaseAndIdNot(String code, Long id);
}
