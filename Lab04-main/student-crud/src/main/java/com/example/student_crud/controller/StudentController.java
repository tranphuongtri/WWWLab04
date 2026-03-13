package com.example.student_crud.controller;

import com.example.student_crud.model.Student;
import com.example.student_crud.model.Subject;
import com.example.student_crud.service.StudentService;
import com.example.student_crud.repository.SubjectRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;
    private final SubjectRepository subjectRepository;

    // Hiển thị danh sách sinh viên
    @GetMapping
    public String list(Model model) {

        model.addAttribute("students", service.getAll());
        model.addAttribute("student", new Student());
        model.addAttribute("subject", new Subject());

        model.addAttribute("subjects", subjectRepository.findAll());

        return "students";
    }

    // Lưu sinh viên
    @PostMapping("/save")
    public String save(@Valid Student student,
                       BindingResult result,
                       Model model) {

        if (result.hasErrors()) {

            model.addAttribute("students", service.getAll());
            model.addAttribute("subjects", subjectRepository.findAll());

            return "students";
        }

        service.save(student);

        return "redirect:/students";
    }

    // Edit
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {

        model.addAttribute("student", service.getById(id));
        model.addAttribute("students", service.getAll());
        model.addAttribute("subjects", subjectRepository.findAll());

        return "students";
    }

    // Delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {

        service.delete(id);

        return "redirect:/students";
    }

    // 🔎 Search Student
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {

        List<Student> students = service.search(keyword);

        model.addAttribute("students", students);
        model.addAttribute("student", new Student());
        model.addAttribute("subjects", subjectRepository.findAll());

        return "students";
    }
}