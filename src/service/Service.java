package service;

import static utils.Util.*;

import dto.CenterDto;
import dto.CourseDTO;
import entity.Course;
import entity.StudyCenter;
import repository.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public class Service {
    Repository repository = new Repository();

    public boolean createCenter(CenterDto dto) {
        StudyCenter centerbyName = repository.getCenterbyName(dto.name());
        if (Objects.nonNull(centerbyName)) {
            return false;
        }

        StudyCenter studyCenter = new StudyCenter(getCenterId(), dto.name(), dto.address(), LocalDate.now());
        String str = "%d#%s#%s#%s";
        String newStr = str.formatted(studyCenter.getId(), studyCenter.getName(), studyCenter.getAddress(), studyCenter.getDate());
        repository.createCenter(newStr);
        return true;
    }

    public List<String> getAllCenter() {
        List<String> allCenterList = repository.getAllCenterList();
        if (allCenterList == null) {
            return Collections.emptyList();
        }
        return allCenterList;
    }


    public boolean saveCourse(CourseDTO courseDTO) {
        Course courseByName = repository.getCourseByName(courseDTO.name(), courseDTO.CenterID());
        if (Objects.nonNull(courseByName)) {
            return false;
        }
        Course courses = new Course(getCourseId(), courseDTO.name(), LocalDate.now(), courseDTO.CenterID());
        String str = "%d#%s#%s#%d";
        String formatted = str.formatted(courses.getId(), courses.getName(), courses.getDate().toString(), courses.getStudyCenterId());
        repository.saveCourse(formatted);
        return true;
    }

    public String showCourseById(int centerID) {
        List<String> allCenterList = repository.getAllCenterList();
        if (allCenterList == null) {
            return null;

        }
        for (String s : allCenterList) {
            String[] split = s.split("#");
            if (Integer.parseInt(split[0]) == centerID) {
                return s;
            }
        }
        return null;
    }

    public List<String> showAllcourses(int centerId) {
        List<String> allCourses = repository.getAllCourses();
        List<String> newList = new ArrayList<>();
        for (String a : allCourses) {
            String[] split = a.split("#");
            if (Integer.parseInt(split[3]) == centerId) {
                newList.add(a);
            }
        }

        return newList;
    }

    public String showModuleById(int courseId) {
        List<String> allCourses = repository.getAllCourses();
        for (String allCours : allCourses) {
            String[] split = allCours.split("#");
            if(Integer.parseInt(split[0])==courseId){
                return allCours;
            }        }
        return null;
    }

    public void createModule(int courseId) {

    }
}
