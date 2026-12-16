import java.util.Scanner;
public class Table {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Table which you want : ");
        int n = sc.nextInt();
        System.out.println("table for "+ n);

        for (int i=1;i<=10;i++){
            System.out.println(n+" * "+i+" = "+(n*i));

        }
    }
}
