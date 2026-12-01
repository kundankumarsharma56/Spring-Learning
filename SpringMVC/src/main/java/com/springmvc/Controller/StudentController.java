
package com.springmvc.Controller;

import com.springmvc.Entity.StudentData;
import com.springmvc.Service.StudentService;
import com.springmvc.Service.CourseService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(
            StudentService studentService,
            CourseService courseService) {

        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping("/")
    public String showEnquiryForm(Model model) {

        model.addAttribute("studentData", new StudentData());
        model.addAttribute("courses", courseService.getAllCourses());

        return "enquiry";
    }

    @PostMapping("/submit-enquiry")
    public String submitEnquiry(
            @ModelAttribute("studentData") StudentData studentData,
            @RequestParam("courseId") Integer courseId,
            @RequestParam("scheduleId") Integer scheduleId,
            @RequestParam("mode") String mode) {

        StudentData savedStudent = studentService.saveEnquiry(
                studentData,
                courseId,
                scheduleId,
                mode
        );

        return "redirect:/course-details/" + savedStudent.getUserid();
    }

    @GetMapping("/course-details/{studentId}")
    public String showCourseDetails(
            @PathVariable Integer studentId,
            Model model) {

        model.addAttribute(
                "enquiry",
                studentService.getEnquiryById(studentId)
        );

        return "course-details";
    }
}
