package com.sms.controller;
import com.sms.entity.Student;
import com.sms.repository.*;
import com.sms.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/students")
public class StudentController {
    private final StudentRepository students;
    private final SubjectRepository subjects;
    private final StudentService service;

    public StudentController(StudentRepository students, SubjectRepository subjects, StudentService service) {
        this.students = students;
        this.subjects = subjects;
        this.service = service;
    }

    @GetMapping String list(@RequestParam(defaultValue = "") String q, Model model) {
        model.addAttribute("students", service.search(q));
        model.addAttribute("q", q);
        return "students";
    }
    @GetMapping("/new") String create(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }
    @GetMapping("/{id}/edit") String edit(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.get(id));
        return "student-form";
    }
    @PostMapping("/save") String save(@Valid @ModelAttribute("student") Student student, BindingResult result, RedirectAttributes flash) {
        if (student.getId() != null) service.get(student.getId());
        long id = student.getId() == null ? -1 : student.getId();
        if (students.existsByRollNumberIgnoreCaseAndIdNot(student.getRollNumber(), id))
            result.rejectValue("rollNumber", "duplicate", "is already in use");
        if (students.existsByEmailIgnoreCaseAndIdNot(student.getEmail(), id))
            result.rejectValue("email", "duplicate", "is already in use");
        if (result.hasErrors()) return "student-form";
        students.save(student);
        flash.addFlashAttribute("success", "Student saved");
        return "redirect:/students";
    }
    @GetMapping("/{id}") String view(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.get(id));
        model.addAttribute("perf", service.performance(id));
        model.addAttribute("subjects", subjects.findAll());
        return "student-view";
    }
    @PostMapping("/{id}/marks") String mark(@PathVariable Long id, @RequestParam Long subjectId, @RequestParam int score, RedirectAttributes flash) {
        service.saveMark(id, subjectId, score);
        flash.addFlashAttribute("success", "Marks saved");
        return "redirect:/students/" + id;
    }
    @PostMapping("/{id}/delete") String delete(@PathVariable Long id, RedirectAttributes flash) {
        students.delete(service.get(id));
        flash.addFlashAttribute("success", "Student deleted");
        return "redirect:/students";
    }
}
