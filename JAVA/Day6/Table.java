import java.util.Scanner;
public class Table {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Table which you want : ");
        int n = sc.nextInt();
        System.out.println()

        for (int i=1;i<=10;i++){
            System.out.println(n+" * "+i+" = "+(n*i));

        }
    }
}
