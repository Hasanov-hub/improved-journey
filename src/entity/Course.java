package entity;

import java.time.LocalDate;

public class Course extends ParentforSC{
    private final int StudyCenterId;

    public Course(int id, String name, LocalDate date, int studyCenterId) {
        super(id, name, date);
        StudyCenterId = studyCenterId;
    }
    public int getStudyCenterId() {
        return StudyCenterId;
    }
}
