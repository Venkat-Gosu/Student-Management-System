package com.sms.repository;
import com.sms.entity.Mark;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface MarkRepository extends JpaRepository<Mark, Long> {
    List<Mark> findByStudentId(Long studentId);
    Optional<Mark> findByStudentIdAndSubjectId(Long studentId, Long subjectId);
}
