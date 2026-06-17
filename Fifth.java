import java.util.*;
public class Fifth{
    public static void main(String [] abc){
        //Find the greater of two numbers.
        System.out.println("Enter a number to find the greatest of two numbers ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number : ");
        int num1=sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int num2=sc.nextInt();
        if(num1>=num2){
            System.out.println("Number one is greatest");
        }else{
            System.out.println("Number two is greatest");
        }
    }
}