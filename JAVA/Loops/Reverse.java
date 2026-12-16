
import java.util.Scanner;
public class Reverse {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Digit : ");
        int digit=sc.nextInt();

        int rev=0;
        while (digit>0) {
            int num=digit%10;  //to extract last digit
            rev=rev*10+num; 
            digit/=10;  //removes last digit
        }
        System.out.println("Reverse Digit : "+rev);
    }
}
