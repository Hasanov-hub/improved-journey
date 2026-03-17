package entity;

import java.time.LocalDateTime;

public class Module extends ParentforLM {

    private  final int moduleID;

    public Module(int id, String name, LocalDateTime date, int moduleID) {
        super(id, name, date);
        this.moduleID = moduleID;
    }

    public int getModuleID() {
        return moduleID;
    }
}
