package com.controller;

import com.model.Course;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CourseController {

    List<Course> courses = new ArrayList<>();

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("courses", courses);
        return "index";
    }

    @PostMapping("/add")
    public String addCourse(@RequestParam String name) {
        courses.add(new Course(name));
        return "redirect:/";
    }
}