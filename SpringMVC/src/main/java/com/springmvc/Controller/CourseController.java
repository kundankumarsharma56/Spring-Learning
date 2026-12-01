
package com.springmvc.Controller;

import com.springmvc.Entity.Course;
import com.springmvc.Entity.CourseSchedule;
import com.springmvc.Service.CourseService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Manage courses page
    @GetMapping("/courses")
    public String showCourses(Model model) {

        model.addAttribute("course", new Course());
        model.addAttribute("courses", courseService.getAllCourses());
        model.addAttribute("schedule", new CourseSchedule());
        model.addAttribute("allSchedules", courseService.getAllSchedules());

        return "courses";
    }

    // Save a course
    @PostMapping("/save-course")
    public String saveCourse(@ModelAttribute Course course) {

        courseService.saveCourse(course);

        return "redirect:/courses";
    }

    // Save a course schedule
    @PostMapping("/save-schedule")
    public String saveSchedule(
            @RequestParam("courseId") Integer courseId,
            @RequestParam("startDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,
            @RequestParam("timing") String timing,
            @RequestParam("mode") String mode) {

        CourseSchedule schedule = new CourseSchedule();

        schedule.setStartDate(startDate);
        schedule.setTiming(timing);
        schedule.setMode(mode);

        courseService.saveSchedule(courseId, schedule);

        return "redirect:/courses";
    }

    // API: Get available schedules for the selected course and mode
    @ResponseBody
    @GetMapping("/api/courses/{courseId}/schedules")
    public List<ScheduleOption> getSchedules(
            @PathVariable Integer courseId,
            @RequestParam String mode) {

        return courseService
                .getAvailableSchedules(courseId, mode)
                .stream()
                .map(schedule -> new ScheduleOption(
                        schedule.getScheduleId(),
                        schedule.getStartDate(),
                        schedule.getTiming(),
                        schedule.getMode()
                ))
                .toList();
    }

    // Small response object for the schedule API
    public record ScheduleOption(
            Integer scheduleId,
            LocalDate startDate,
            String timing,
            String mode
    ) {
    }
}
