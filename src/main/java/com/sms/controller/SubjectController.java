package com.sms.controller;
import com.sms.entity.Subject;
import com.sms.repository.SubjectRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller @RequestMapping("/subjects")
public class SubjectController {
    private final SubjectRepository subjects;

    public SubjectController(SubjectRepository subjects) {
        this.subjects = subjects;
    }

    @GetMapping String list(@RequestParam(required = false) Long edit, Model model) {
        model.addAttribute("subject", edit == null ? new Subject() : subjects.findById(edit).orElseThrow());
        model.addAttribute("subjects", subjects.findAll());
        return "subjects";
    }
    @PostMapping String save(@Valid @ModelAttribute("subject") Subject subject, BindingResult result, Model model, RedirectAttributes flash) {
        long id = subject.getId() == null ? -1 : subject.getId();
        if (subjects.existsByCodeIgnoreCaseAndIdNot(subject.getCode(), id))
            result.rejectValue("code", "duplicate", "is already in use");
        if (result.hasErrors()) {
            model.addAttribute("subjects", subjects.findAll());
            return "subjects";
        }
        subjects.save(subject);
        flash.addFlashAttribute("success", "Subject saved");
        return "redirect:/subjects";
    }
    @PostMapping("/{id}/delete") String delete(@PathVariable Long id, RedirectAttributes flash) {
        subjects.deleteById(id);
        flash.addFlashAttribute("success", "Subject deleted");
        return "redirect:/subjects";
    }
}
