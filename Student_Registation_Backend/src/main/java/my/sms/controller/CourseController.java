package my.sms.controller;

import my.sms.model.Course;
import my.sms.model.CourseRegistry;
import my.sms.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api") // Optional base path
public class CourseController {

    @Autowired
    CourseService courseService;

    // List all available courses
    @GetMapping("/courses")
    public List<Course> availableCourses() {
        return courseService.availableCourses();
    }

    // List all enrolled students
    @GetMapping("/courses/enrolled")
    public List<CourseRegistry> enrolledStudents() {
        return courseService.enrolledStudents();
    }


    // Enroll a student in a course
    @PostMapping("/courses/register")
    public String enrollCourse(@RequestBody CourseRegistry courseRegistry) {

        String courseId = courseRegistry.getCourse().getId();

        courseService.enrollCourse(
                courseRegistry.getName(),
                courseRegistry.getEmailId(),
                courseId
        );

        return "Congratulations! " + courseRegistry.getName() +
                " Enrollment Successful for Course ID: " + courseId;


    }

    // Update or create a course
    @PutMapping("/courses/update")
    public String addCourse(@RequestBody Course course) {
        courseService.addCourse(
                course.getId(),
                course.getName(),
                course.getTrainer(),
                course.getDurationInWeeks()
        );
        return "Course added/updated successfully: " + course.getName();
    }

    @DeleteMapping("/courses/delete/{id}")
    public String removeCourse(@PathVariable String id) {
        courseService.deleteCourse(id);
        return "Course deleted successfully: " + id;
        }
}
