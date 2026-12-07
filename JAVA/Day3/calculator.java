public class calculator {
    public static void main(String [] args){
        char sym='+';
        int a=10;
        int b=20;
        switch(sym){
            case '+' :
                System.out.println("Addition:"+ (a+b));
                break;
            case '-' :
                System.out.println("Subtraction:"+(a+b));
                break;
            case '*' :
                System.out.println("Multiplication:"+(a+b));
                break;
            case '/' :
                System.out.println("Division:"+(a+b));
                break;
        }

    }
}

