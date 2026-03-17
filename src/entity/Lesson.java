package entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Lesson extends ParentforLM {
    private  final int courseId;

    public Lesson(int id, String name, LocalDateTime date, int courseId) {
        super(id, name, date);
        this.courseId = courseId;
    }

    public int getCourseId() {
        return courseId;
    }
}
