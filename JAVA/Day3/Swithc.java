public class Swithc {
    public static void main(String [] args){

        int day=3;

        switch (day) {
            case 1:
                System.out.print("Sunday");
                break;
            case 2:
                System.out.print("Monday");
                break;
            case 3:
                System.out.print("Tuesday");
                break;
            case 4:
                System.out.print("Wednesday");
                break;
            case 5:
                System.out.print("Thursday");
                break;
            case 6:
                System.out.print("Friday");
                break;
            case 7:
                System.out.print("Saturday");
                break;
        
            default:
                System.out.print("Invalid day");
                break;
        }
    }
}

// Keyword	  Purpose
// switch	  Starts the selection
// case	      Defines a possible matching value
// break	  Exits the switch
// default	  Executes when no case matches

// Important: What happens if you remove break?

// Java continues executing subsequent cases even after finding a match. This is called fall-through.
