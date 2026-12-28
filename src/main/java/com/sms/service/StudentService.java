package com.sms.service;
import com.sms.entity.*;
import com.sms.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service@Transactional
public class StudentService {
    private final StudentRepository students;
    private final SubjectRepository subjects;
    private final MarkRepository marks;

    public StudentService(StudentRepository students, SubjectRepository subjects, MarkRepository marks) {
        this.students = students;
        this.subjects = subjects;
        this.marks = marks;
    }

    public record Performance(List<Mark> marks, int total, int max, double percentage, double gpa) {}

    public List<Student> search(String q) {
        String s = q.trim();
        return students.findByFullNameContainingIgnoreCaseOrRollNumberContainingIgnoreCaseOrderByRollNumber(s, s);
    }
    public Student get(Long id) {
        return students.findById(id).orElseThrow(() -> new NoSuchElementException("Student not found"));
    }
    public Performance performance(Long id) {
        List<Mark> list = marks.findByStudentId(id);
        int total = 0, credits = 0, points = 0;
        for (Mark m : list) {
            total += m.getScore();
            credits += m.getSubject().getCredits();
            points += m.gradePoint() * m.getSubject().getCredits();
        }
        int max = list.size() * 100;
        return new Performance(list, total, max, max == 0 ? 0 : total * 100.0 / max, credits == 0 ? 0 : (double) points / credits);
    }
    public double averageGpa() {
        return students.findAll().stream().map(s -> performance(s.getId()))
                .filter(p -> !p.marks().isEmpty()).mapToDouble(Performance::gpa).average().orElse(0);
    }
    public void saveMark(Long studentId, Long subjectId, int score) {
        if (score < 0 || score > 100) throw new IllegalArgumentException("Marks must be between 0 and 100");
        Mark m = marks.findByStudentIdAndSubjectId(studentId, subjectId).orElseGet(Mark::new);
        m.setStudent(get(studentId));
        m.setSubject(subjects.findById(subjectId).orElseThrow(() -> new NoSuchElementException("Subject not found")));
        m.setScore(score);
        marks.save(m);
    }
}
