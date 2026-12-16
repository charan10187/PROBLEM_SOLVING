import java.util.Scanner;
public class Student {
    /**
     * @param args
     */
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

        if(avg >= 40){
            System.out.printf("Average: %.2f%n",avg);
            System.out.println("true");
        }
        else{
            System.out.printf("Average: %.2f%n",avg);
            System.out.println("false");
        }

        Float marks=avg;
        switch (marks) {
            case Float m when m>=90 -> System.out.println("Gread : A");
            case Float m when m>=75 -> System.out.println("Gread : B");
            case Float m when m>=60 -> System.out.println("Gread : C");
            case Float m when m>=40 -> System.out.println("Gread : D");
            default -> System.out.println("Fail");
        }
        
    }

    private static boolean extracted(float avg) {
        return avg>=40;
    }
}
