package controller;

import static utils.Util.*;

import dto.CenterDto;
import dto.CourseDTO;
import service.Service;
import utils.Util;

import java.security.spec.RSAOtherPrimeInfo;
import java.util.List;

public class Controller {
    Service service = new Service();

    public void start() {
        while (true) {
            System.out.println("""
                    1.Create Study center
                    2.StudyCenter List
                    0.Exit""");
            int menu = getNum("Choose one ");
            if (menu > 2 || menu < 0) {
                System.out.println("Wrong input!");
                continue;
            }
            switch (menu) {
                case 1 -> {
                    createCenter();
                }
                case 2 -> {
                    getAllcenterList();
                }
                case 0 -> {
                    return;
                }

            }

        }

    }

    private void getAllcenterList() {

        List<String> allCenter = service.getAllCenter();
        if (allCenter.isEmpty()) {
            System.out.println("Centers not found!");
        }
        for (String s : allCenter) {
            System.out.println(s);
        }
        chooseID();
    }

    private void createCenter() {
        String centerName = getStr("Enter your center name");
        String centerAddress = getStr("Enter your center address");
        CenterDto dto = new CenterDto(centerName, centerAddress);
        boolean res = service.createCenter(dto);
        if (res) {
            System.out.println("Succesfully created🎉🎉");
        } else {
            System.out.println("This center name already exist");
        }


    }

    public void chooseID() {
        int centerID = getNum("Choose ID");
        System.out.println(service.showCourseById(centerID));
        System.out.println("""
                1.Create course
                2.Course lists
                0.Back""");
        int menu = getNum("Choose one");
        if (menu > 2 || menu < 0) {
            System.out.println("Wrong input!");
            return;
        }
        switch (menu) {
            case 1 -> {
                createCourse(centerID);
            }
            case 2 -> {
                showallCourse(centerID);
            }
            case 0 -> {
                return;
            }

        }
    }


    private void showallCourse(int centerID) {
        List<String> stringList = service.showAllcourses(centerID);
        if (stringList.isEmpty()) {
            System.out.println("Courses not found!");
        }
        for (String s : stringList) {
            System.out.println(s);
        }

    }

    private void createCourse(int centerID) {
        String str = getStr("Enter course name");
        CourseDTO courseDTO = new CourseDTO(str, centerID);
        boolean res = service.saveCourse(courseDTO);
        if (res) {
            System.out.println("Successfully created!");
        } else {
            System.out.println("This course already exist!");
        }
    }

    public void forModule() {
        int courseId = getNum("Choose ID");
        System.out.println(service.showModuleById(courseId));
        while (true) {
            System.out.println("""
                    1. Create Module
                    2. Module List
                    0.Back""");
            int menu = getNum("Choose one");
            if (menu > 2 || menu < 0) {
                System.out.println("Wrong input!");
                return;
            }
            switch (menu) {
                case 1 -> {
                    createModule(courseId);
                }
                case 2 -> {
                    showallModule(courseId);
                }
                case 0 -> {
                    return;
                }


            }
        }
    }

    private void showallModule(int courseId) {

    }

    private void createModule(int courseId) {
        service.createModule(courseId);

    }
}
