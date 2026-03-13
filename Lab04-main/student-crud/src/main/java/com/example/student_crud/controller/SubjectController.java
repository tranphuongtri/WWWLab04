package com.example.student_crud.controller;

import com.example.student_crud.model.Subject;
import com.example.student_crud.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectRepository repository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("subjects", repository.findAll());
        model.addAttribute("subject", new Subject());
        return "subjects";
    }

    @PostMapping("/save")
    public String save(Subject subject){
        repository.save(subject);
        return "redirect:/subjects";
    }

}
