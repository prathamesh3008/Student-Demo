package com.learning.demo.controllers;

import com.learning.demo.model.Student;
import com.learning.demo.repo.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String openPage(Model model) {
        model.addAttribute("student", new Student());
        return "student";
    }

    @PostMapping("/saveAll")
    public String saveAll(@ModelAttribute Student student, Model model) {

        if (student.getRollNo() == null) {
            model.addAttribute("error", "Roll No is required");
            model.addAttribute("student", student);
            return "student";
        }

        Student existing = repository.findByRollNo(student.getRollNo())
                .orElseGet(() -> {
                    Student s = new Student();
                    s.setRollNo(student.getRollNo());
                    s.setName(student.getName());
                    s.setStd(student.getStd());
                    s.setDiv(student.getDiv());
                    return s;
                });

        if (student.getName() != null) existing.setName(student.getName());
        if (student.getStd() != null) existing.setStd(student.getStd());
        if (student.getDiv() != null) existing.setDiv(student.getDiv());

        existing.setSem1Marks(cleanMarks(student.getSem1Marks()));
        existing.setSem2Marks(cleanMarks(student.getSem2Marks()));

        int sem1Total = sumMarks(existing.getSem1Marks());
        int sem2Total = sumMarks(existing.getSem2Marks());

        existing.setSem1Total(sem1Total);
        existing.setSem2Total(sem2Total);

        existing.setSem1Percentage((sem1Total / 600.0) * 100);
        existing.setSem2Percentage((sem2Total / 600.0) * 100);

        existing.setSem1Result(calculateResult(existing.getSem1Marks()));
        existing.setSem2Result(calculateResult(existing.getSem2Marks()));

        if ("PASS".equals(existing.getSem2Result())) {
            existing.setStd(promoteStd(existing.getStd()));
        }

        repository.save(existing);
        model.addAttribute("student", existing);
        model.addAttribute("success", "Student data saved successfully");

        return "student";
    }

    private List<Integer> cleanMarks(List<Integer> marks) {
        if (marks == null) {
            return List.of(0, 0, 0, 0, 0, 0);
        }
        return marks.stream()
                .map(m -> m == null ? 0 : m)
                .collect(Collectors.toList());
    }

    private int sumMarks(List<Integer> marks) {
        return marks.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    private String promoteStd(String std) {
        if (std == null || std.isBlank()) {
            return std;
        }

        List<String> order = List.of(
                "1","2","3","4","5","6",
                "7","8","9","10","11","12",
                "FY","SY","TY"
        );

        int index = order.indexOf(std);
        if (index == -1 || index == order.size() - 1) {
            return std;
        }
        return order.get(index + 1);
    }

    private String calculateResult(List<Integer> marks) {
        boolean allPass = marks.stream()
                .allMatch(m -> m >= 35);
        return allPass ? "PASS" : "FAIL";
    }
}