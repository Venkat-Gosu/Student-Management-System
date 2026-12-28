package com.sms.controller;
import com.sms.entity.Student;
import com.sms.repository.StudentRepository;
import com.sms.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Controller
public class PageController {
    private final StudentRepository students;
    private final StudentService service;

    public PageController(StudentRepository students, StudentService service) {
        this.students = students;
        this.service = service;
    }

    @GetMapping("/login") String login() { return "login"; }

    @GetMapping("/") String dashboard(Model model) {
        List<Student> all = students.findAll();
        model.addAttribute("total", all.size());
        model.addAttribute("departments", all.stream().map(Student::getDepartment).distinct().count());
        model.addAttribute("courses", all.stream().map(Student::getCourse).distinct().count());
        model.addAttribute("gpa", service.averageGpa());
        model.addAttribute("recent", students.findTop5ByOrderByIdDesc());
        model.addAttribute("byDept", count(all, Student::getDepartment));
        model.addAttribute("byYear", count(all, s -> "Year " + s.getYearOfStudy()));
        return "dashboard";
    }
    private Map<String, Long> count(List<Student> list, Function<Student, String> key) {
        return list.stream().collect(Collectors.groupingBy(key, TreeMap::new, Collectors.counting()));
    }
}
