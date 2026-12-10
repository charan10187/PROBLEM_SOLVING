import java.util.Scanner;
public class Count {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a positive digit: ");
        int number = sc.nextInt();
        int count=0;

        while (number>0){ 
            count+=1;
            number/=10; //removes last digit from number

        }
        System.out.println(count);
    }
}
