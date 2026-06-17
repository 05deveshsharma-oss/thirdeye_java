import java.util.*;
import javax.sound.sampled.SourceDataLine;
public class Tenth{
    public static void main(String [] abc){
        //Find the smaller of two numbers.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 1st number to check which one is smaller : ");
        int num1=sc.nextInt();
        System.out.print("Enter a 2nd number to check which one is smaller : ");
        int num2=sc.nextInt();
        if(num1<num2){
            System.out.println("number 1 is smaller");
        }else

            System.out.println("number 2 is smaller");
    }
}