package repository;

import entity.Course;
import entity.StudyCenter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static utils.Util.*;

public class Repository {
    Path path = Path.of("study_center/center.txt");
    Path pathForCourse=Path.of("study_center/course.txt");
    Path pathForModule=Path.of("study_center/module.txt");

    public void initialAttemptForCenter() {
        if (Files.exists(path)) {
            try {
                List<String> stringList = Files.readAllLines(path);
                if (!stringList.isEmpty()) {
                    String last = stringList.get(stringList.size() - 1);
                    String[] split = last.split("#");
                    centerId = new AtomicInteger(Integer.parseInt(split[0]) + 1);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
    public void initialAttemptForCourse() {
        if (Files.exists(pathForCourse)) {
            try {
                List<String> stringList = Files.readAllLines(pathForCourse);
                if (!stringList.isEmpty()) {
                    String last = stringList.get(stringList.size() - 1);
                    String[] split = last.split("#");
                    courseId = new AtomicInteger(Integer.parseInt(split[0]) + 1);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
    public void initialAttemptForModule() {
        if (Files.exists(pathForModule)) {
            try {
                List<String> stringList = Files.readAllLines(pathForModule);
                if (!stringList.isEmpty()) {
                    String last = stringList.get(stringList.size() - 1);
                    String[] split = last.split("#");
                    moduleId = new AtomicInteger(Integer.parseInt(split[0]) + 1);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }





    public void createCenter(String list) {
        if (!Files.exists(path)) {
            try {
                Files.createFile(path);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            Files.writeString(path, list + "\n", StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void saveCourse(String course){
        if(!Files.exists(pathForCourse)){
            try {
                Files.createFile(pathForCourse);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            Files.writeString(pathForCourse,course+"\n",StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveModule(String module){
       if(!Files.exists(pathForModule)){
           try {
               Files.createFile(pathForModule);
           } catch (IOException e) {
               throw new RuntimeException(e);
           }
       }

        try {
            Files.writeString(pathForModule,module+"\n",StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }




    public StudyCenter getCenterbyName(String name) {
        if (Files.exists(path)) {
            try {
                List<String> stringList = Files.readAllLines(path);
                for (String s : stringList) {
                    String[] split = s.split("#");
                    if (split[1].equals(name)) {
                        StudyCenter studyCenter = new StudyCenter(Integer.parseInt(split[0]), split[1], split[2], LocalDate.parse(split[3]));
                        return studyCenter;
                    }
                    return null;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    public Course getCourseByName(String name,int centerId){
        if(Files.exists(pathForCourse)){
            try {
                List<String> stringList = Files.readAllLines(pathForCourse);
                for (String s : stringList) {
                    String[] split = s.split("#");
                   if(split[1].equals(name)&&Integer.parseInt(split[3])==centerId){
                       Course course=new Course(Integer.parseInt(split[0]),split[1],LocalDate.parse(split[2]),Integer.parseInt(split[3]) );
                       return course;
                   }                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }
      return null;
    }
    public List<String> getAllCenterList() {
        try {
            List<String> stringList = Files.readAllLines(path);
            return stringList;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public List<String> getAllCourses(){
        try {
            List<String> stringList = Files.readAllLines(pathForCourse);
            return stringList;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public List<String> getAllModules(){
        try {
            List<String> stringList = Files.readAllLines(pathForModule);
            return stringList;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }




    {
        initialAttemptForCenter();
        initialAttemptForCourse();
        initialAttemptForModule();
    }
}


