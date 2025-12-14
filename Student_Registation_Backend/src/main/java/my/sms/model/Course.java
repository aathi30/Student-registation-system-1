package my.sms.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {

    @Id
    private String course_id ;
    private String course_name;
    private String trainer;
    private int durationInWeeks;

    // Parameterized constructor
    public Course(String id, String name, String trainer, int durationInWeeks) {
        this.course_id = id;
        this.course_name = name;
        this.trainer = trainer;
        this.durationInWeeks = durationInWeeks;
    }

    // Default constructor required by JPA
    public Course() {
    }

    public String getId() {
        return course_id;
    }

    public void setId(String id) {
        this.course_id = id;
    }

    public String getName() {
        return course_name;
    }

    public void setName(String name) {
        this.course_name = name;
    }

    public String getTrainer() {
        return trainer;
    }

    public void setTrainer(String trainer) {
        this.trainer = trainer;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }
}
