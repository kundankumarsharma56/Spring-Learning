
package com.springmvc.Service;

import com.springmvc.Entity.Course;
import com.springmvc.Entity.CourseSchedule;
import com.springmvc.Repo.RepoOfCourse;
import com.springmvc.Repo.RepoOfCourseSchedule;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final RepoOfCourse repoOfCourse;
    private final RepoOfCourseSchedule repoOfCourseSchedule;

    public CourseService(
            RepoOfCourse repoOfCourse,
            RepoOfCourseSchedule repoOfCourseSchedule) {

        this.repoOfCourse = repoOfCourse;
        this.repoOfCourseSchedule = repoOfCourseSchedule;
    }

    public Course saveCourse(Course course) {
        return repoOfCourse.save(course);
    }

    public List<Course> getAllCourses() {
        return repoOfCourse.findAll();
    }

    public Course getCourseById(Integer courseId) {

        return repoOfCourse.findById(courseId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Course not found"));
    }

    public CourseSchedule saveSchedule(
            Integer courseId,
            CourseSchedule schedule) {

        Course course = getCourseById(courseId);

        schedule.setCourse(course);
        schedule.setAvailable(true);

        return repoOfCourseSchedule.save(schedule);
    }

    public List<CourseSchedule> getAvailableSchedules(
            Integer courseId,
            String mode) {

        return repoOfCourseSchedule
                .findByCourse_CourseIdAndModeAndAvailableTrueOrderByStartDateAscTimingAsc(
                        courseId,
                        mode
                );
    }

    public List<CourseSchedule> getAllSchedules() {
        return repoOfCourseSchedule.findAll();
    }

}
