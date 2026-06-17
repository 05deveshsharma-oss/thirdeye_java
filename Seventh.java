import java.util.*;
import javax.sound.sampled.SourceDataLine;
public class Seventh{
    public static void main(String [] abc){
        //Check whether a number is divisible by 5.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check whether a number is divisible by 5: ");
        int num=sc.nextInt();
        if(num%5==0){
            System.out.println("Divisible by 5");
        }else

            System.out.println("Not divisible by 5");
    }
}