

// with logical operators we can check two conditions at a time
// &&    AND - both conditions must be true
// \|\|  OR  - at least one condition must be true 
// !     NOT - opposite to the condition 

public class Logical{
    public static void main(String [] args){
        int age = 22;
        boolean hasLicense = true;

        if (age >= 18 && hasLicense) {
            System.out.println("Eligible to drive");
        }
        else {
            System.out.println("Not eligible");
        }
    
    }

}

