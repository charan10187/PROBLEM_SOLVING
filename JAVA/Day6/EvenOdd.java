
public class EvenOdd {
    static boolean isEven(int n){
        return n%2==0;
    }    

    public static void main(String [] args){
        if (isEven(6)){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
}
