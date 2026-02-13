package com.learning.demo.controllers;
import org.springframework.web.bind.annotation.RequestParam;
import com.learning.demo.model.Student;
import java.util.ArrayList;
import java.util.List;
import com.learning.demo.repo.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import java.util.stream.Collectors;

@Controller
public class StudentController {
    private List<Student> studentsList=new ArrayList<>();
    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String openPage(Model model) {

        studentsList.clear();

        Student student = new Student();

        student.getSubjectNames().add("");
        student.getSem1Marks().add(0);
        student.getSem2Marks().add(0);

        studentsList.add(student);

        model.addAttribute("studentsList", studentsList);

        return "student";
    }
    @PostMapping("/saveAll")
    public String saveAll(@ModelAttribute("studentsList") ArrayList<Student> studentsList,
                          Model model)
    {
        this.studentsList=studentsList;
        for (Student student : studentsList) {

            if (student.getRollNo() == null) continue;

            int sem1Total = 0;
            for (Integer m : student.getSem1Marks()) {
                if (m != null) sem1Total += m;
            }

            int sem2Total = 0;
            for (Integer m : student.getSem2Marks()) {
                if (m != null) sem2Total += m;
            }

            student.setSem1Total(sem1Total);
            student.setSem2Total(sem2Total);

            int subjectCount = student.getSubjectNames().size();

            student.setSem1Percentage(subjectCount == 0 ? 0 : (sem1Total * 100.0) / (subjectCount * 100));
            student.setSem2Percentage(subjectCount == 0 ? 0 : (sem2Total * 100.0) / (subjectCount * 100));

            student.setSem1Result(calculateResult(student.getSem1Marks()));
            student.setSem2Result(calculateResult(student.getSem2Marks()));

            if ("PASS".equals(student.getSem2Result())) {
                student.setStd(promoteStd(student.getStd()));
            }

            repository.save(student);
        }

        model.addAttribute("studentsList", studentsList);

        model.addAttribute("success", "Students saved successfully");

        return "student";
    }
    @PostMapping("/addStudent")
    public String addStudent(@ModelAttribute("studentsList") ArrayList<Student> studentsList,
                             Model model) {

        this.studentsList = studentsList;

        Student student = new Student();

        student.getSubjectNames().add("");
        student.getSem1Marks().add(0);
        student.getSem2Marks().add(0);

        this.studentsList.add(student);

        model.addAttribute("studentsList", this.studentsList);

        return "student";
    }
    @GetMapping("/search")
    public String searchStudent(@RequestParam Integer rollNo, Model model)
    {
        studentsList.clear();

        Student student=repository.findById(rollNo).orElse(null);

        if(student==null)
        {
            student=new Student();
            student.getSubjectNames().add("");
            student.getSem1Marks().add(0);
            student.getSem2Marks().add(0);

            model.addAttribute("error","No record found");
        }

        studentsList.add(student);

        model.addAttribute("studentsList",studentsList);

        return "student";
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