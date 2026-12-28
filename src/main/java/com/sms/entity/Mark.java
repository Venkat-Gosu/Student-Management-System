package com.sms.entity;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity @Table(name = "marks", uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "subject_id"}))

public class Mark {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false) @OnDelete(action = OnDeleteAction.CASCADE) private Student student;
    @ManyToOne(optional = false) @OnDelete(action = OnDeleteAction.CASCADE) private Subject subject;
    private int score;
    public int gradePoint() { return score < 40 ? 0 : Math.min(10, score / 10 + 1); }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
}
