import java.util.*;
public class Third{
    public static void main(String [] abc){
        //Check whether a number is even or odd.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check whether a number is Even or Odd! ");
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("Number is Even");
        }else{
            System.out.println("Number is Odd");
        }
    }
}