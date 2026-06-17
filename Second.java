import java.util.*;
public class Second{
    public static void main(String [] abc){
        //Check whether a number is zero.
        Scanner obj= new Scanner(System.in);
        System.out.print("Enter the value of num to check whether a number is Zero or not? : ");
        int num=obj.nextInt();
        if(num==0){
            System.out.println("Number is Zero");
        }else
            System.out.println("Not Zero");
    }
}