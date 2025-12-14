package my.sms.service;

import my.sms.model.Course;
import my.sms.model.CourseRegistry;
import my.sms.repo.CourseRegistryRepo;
import my.sms.repo.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    @Autowired
    CourseRegistryRepo courseRegistryRepo;

    public List<Course> availableCourses() {
        return courseRepo.findAll();
    }

    public List<CourseRegistry> enrolledStudents() {
        return courseRegistryRepo.findAll();
    }

    public void enrollCourse(String name, String emailId, String course_id) {
        Course course = courseRepo.findById(course_id).orElseThrow(() -> new RuntimeException("Course not found"));
        CourseRegistry courseRegistry = new CourseRegistry(name,emailId,course);
        courseRegistryRepo.save(courseRegistry);
    }

    public void addCourse(String courseId, String courseName, String trainer, int durationInWeeks) {
        Course courseadd = new Course(courseId, courseName, trainer, durationInWeeks);
        courseRepo.save(courseadd);
    }
    public void deleteCourse(String courseId) {
        courseRepo.deleteById(courseId);
    }

}
