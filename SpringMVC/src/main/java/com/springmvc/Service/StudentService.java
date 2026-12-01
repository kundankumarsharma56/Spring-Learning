
package com.springmvc.Service;

import com.springmvc.Entity.Course;
import com.springmvc.Entity.CourseSchedule;
import com.springmvc.Entity.StudentData;

import com.springmvc.Repo.RepoOfCourse;
import com.springmvc.Repo.RepoOfCourseSchedule;
import com.springmvc.Repo.RepoOfStudent;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService {

    private final RepoOfStudent repoOfStudent;
    private final RepoOfCourse repoOfCourse;
    private final RepoOfCourseSchedule repoOfCourseSchedule;

    public StudentService(
            RepoOfStudent repoOfStudent,
            RepoOfCourse repoOfCourse,
            RepoOfCourseSchedule repoOfCourseSchedule) {

        this.repoOfStudent = repoOfStudent;
        this.repoOfCourse = repoOfCourse;
        this.repoOfCourseSchedule = repoOfCourseSchedule;
    }

    @Transactional
    public StudentData saveEnquiry(
            StudentData studentData,
            Integer courseId,
            Integer scheduleId,
            String mode) {

        Course course = repoOfCourse.findById(courseId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Course not found"));

        CourseSchedule schedule =
                repoOfCourseSchedule.findById(scheduleId)
                        .orElseThrow(() ->
                                new IllegalArgumentException("Schedule not found"));

        if (!schedule.isAvailable()) {
            throw new IllegalArgumentException("Schedule is unavailable");
        }

        if (!schedule.getCourse().getCourseId().equals(courseId)) {
            throw new IllegalArgumentException(
                    "Selected schedule does not belong to this course");
        }

        if (!schedule.getMode().equalsIgnoreCase(mode)) {
            throw new IllegalArgumentException("Invalid course mode");
        }

        studentData.setCourse(course);
        studentData.setCourseSchedule(schedule);

        if ("Online".equalsIgnoreCase(mode)) {
            studentData.setPreferredLocation(null);
        }

        return repoOfStudent.save(studentData);
    }

    @Transactional(readOnly = true)
    public StudentData getEnquiryById(Integer studentId) {

        return repoOfStudent.findById(studentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Enquiry not found"));
    }
}
