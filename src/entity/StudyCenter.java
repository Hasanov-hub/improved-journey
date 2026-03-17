package entity;

import java.time.LocalDate;

public class StudyCenter extends ParentforSC {
    private String address;
    public StudyCenter(int id, String name, String address,LocalDate date ) {
        super(id, name, date);
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "StudyCenter{" +" ID : "+super.getId()+
                 "Name : "+ super.getName()+
                "address='" + address + '\'' +
                '}';
    }
}
