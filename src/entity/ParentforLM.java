package entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ParentforLM {
    private  final int id;
    private String name;
    private LocalDateTime date;

    public ParentforLM(int id, String name, LocalDateTime date) {
        this.id = id;
        this.name = name;
        this.date = date;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
