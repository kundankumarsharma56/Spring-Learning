
package com.springmvc.Repo;

import com.springmvc.Entity.CourseSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RepoOfCourseSchedule
        extends JpaRepository<CourseSchedule, Integer> {

    List<CourseSchedule>
    findByCourse_CourseIdAndModeAndAvailableTrueOrderByStartDateAscTimingAsc(
            Integer courseId,
            String mode
    );

}
