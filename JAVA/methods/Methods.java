package Day6;

public class Methods {
    static int add(int a, int b){
        return a+b;
    }
    static void greet(String name){
        System.out.println("Hi! "+ name +" Bro");
    }
    public static void main(String [] args){
        greet("Charan");
        int result =add(10,20);
        System.out.println(result);
    }

    }
