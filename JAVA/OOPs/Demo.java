class Calculator {
    public int add(int a, int b){
       int result=a+b;
       return result; 
    }
}

public class Demo {
    public static void main(String [] args){
        int num1=10;
        int num2=20;

        Calculator calc = new Calculator();

        int result= calc.add(num1,num2);

        System.out.println(result);
    }
    
}

// class is a blueprint and and object is something built using the class

// every thing is an object in programming even we are objects. the human body is considered as class 

// in simple words the class which does not represent any thing specific then it is called class
// objects which points to something like charan, car, hp laptop etc..

// here laptop is class amd hp laptop is an object


// class defination :class os a collection of entities 
// object defination : object is a entity of a class