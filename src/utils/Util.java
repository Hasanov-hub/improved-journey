package utils;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class Util {

  static   Scanner scannerNum=new Scanner(System.in);
     static Scanner scannerStr=new Scanner(System.in);

     public static AtomicInteger centerId=new AtomicInteger(1);
     public static AtomicInteger courseId=new AtomicInteger(10);
     public static AtomicInteger moduleId=new AtomicInteger(20);
     public  static  int getCenterId(){
         return centerId.getAndIncrement();
     }
     public  static  int getModuleId(){
         return moduleId.getAndIncrement();
     }
    public  static  int getCourseId(){
        return courseId.getAndIncrement();
    }
    public  static int getNum(String text){
        System.out.print(text+ " : ");
        while (true){
            try {
                AtomicInteger i = new AtomicInteger(scannerNum.nextInt());
                return i.get();
            }
            catch (InputMismatchException e){
                System.out.println("Wrong input❗ | "+ e.getMessage());
                scannerNum.next();
                System.out.print(text+ " : ");

            }
           }

    }
    public static  String  getStr(String text){
        System.out.print(text+ " : ");
        AtomicReference<String> s = new AtomicReference<>(scannerStr.nextLine());
        return s.get();
    }

}
