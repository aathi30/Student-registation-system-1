package my.sms.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import my.sms.model.Course;
@Repository
public interface CourseRepo extends JpaRepository<Course,String> {
}
