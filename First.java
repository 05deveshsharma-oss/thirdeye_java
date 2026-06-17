import java.util.*;
public class First{
    public static void main(String [] abc){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check whether a number is positive or negative! ");
        int num=sc.nextInt();
        if(num>=1){
            System.out.println("Number is positive!");
        }else{
            System.out.println("Number is negative");
        }
    }
}