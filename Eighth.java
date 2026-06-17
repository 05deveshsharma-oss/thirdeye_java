import java.util.*;
import javax.sound.sampled.SourceDataLine;
public class Eighth{
    public static void main(String [] abc){
        //Check whether a number is divisible by 10.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check whether a number is divisible by 10: ");
        int num=sc.nextInt();
        if(num%10==0){
            System.out.println("Divisible by 10");
        }else

            System.out.println("Not divisible by 10");
    }
}