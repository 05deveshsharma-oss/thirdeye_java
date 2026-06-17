import java.util.*;
public class Fourth{
    public static void main(String [] abc){
        //Check whether a person is eligible to vote (age ≥ 18).
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age to check whether a person is eligible to vote : ");
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("Person is eligible to vote");
        }else{
            System.out.println("Person is not eligible to vote");
        }
    }
}