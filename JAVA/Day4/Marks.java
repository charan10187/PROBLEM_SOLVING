
import java.util.Scanner;
public class Marks {
    public static void main(String [] args){
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter your name");
        String name = sc.nextLine();

        System.out.println("Enter your age");
        int age =sc.nextInt();
        
        System.out.print(name+" will be "+(age+1)+" next year");
    }
}
