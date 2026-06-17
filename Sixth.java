import java.util.*;
public class Sixth{
    public static void main(String [] abc){
        //Check whether a character is a vowel or consonant.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Characters betweent (A-Z) or (a-z) to check whether a number is vowels or consonat : ");
        char ch=sc.next().charAt(0);
        if(ch =='A' || ch=='a' || ch=='E' || ch=='e' || ch== 'I' || ch=='i' || ch=='O' || ch=='o' || ch=='U' || ch=='u'){
            System.out.println(" character is vowel");
        }else if(ch>='A' && ch<='Z' || ch>='a' && ch<='z'){
            System.out.println("character is consonant");

        }
        else{
            System.out.println("Not alphabet");
        }
    }
}