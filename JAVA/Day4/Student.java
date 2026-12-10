import java.util.Scanner;
public class Student {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter Sub 1 Marks");
        float s1 = sc.nextInt();
        
        System.out.println("Enter Sub 2 Marks");
        float s2 = sc.nextInt();
        
        System.out.println("Enter Sub 3 Marks");
        float s3 = sc.nextInt();

        float total=s1+s2+s3;
        
        System.out.printf("Total: %.2f%n", total);
        
        float avg = total/3;

        if(avg>=40){
            System.out.printf("Average: %.2f%n",avg);
            System.out.println("true");
        }
        else{
            System.out.printf("Average: %.2f%n",avg);
            System.out.println("false");

        switch (avg) {
            case (avg>=90):
                System.out.println("Gread : A");
                break;
            case (avg<=90 && avg>75):
                System.out.println("Gread : B");
                break;
            case (avg<=75 && avg>60):
                System.out.println("Gread : C");
                break;
            case (avg<=60 && avg>40):
                System.out.println("Gread : D");
                break;
            default:
                System.out.println("Gread : D");
                break;
        }
        }
    }
}
