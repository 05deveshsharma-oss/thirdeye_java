import java.util.*;
import javax.sound.sampled.SourceDataLine;
public class Ninth{
    public static void main(String [] abc){
        //Check whether a student passed or failed (marks ≥ 40).
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a marks of student to check whether a student is passed or failed ");
        int marks=sc.nextInt();
        if(marks>40){
            System.out.println("Student is passed");
        }else

            System.out.println("Not passed! Student is failed");
    }
}