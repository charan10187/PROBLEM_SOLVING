import java.util.Arrays;

public class ArrayString{
    public static void main(String[] args){

        int[] nums={10,20,30,40};

        // 1D Array
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));   // [10, 20, 30, 40]

        // 2D Array
        int[][] grid={{1,2,3,4},{5,6,7,8}};

        System.out.println("["+grid[0][3]+"]");


        String s = "Hello World";

        System.out.println(s.length() );   // 11
        System.out.println(s.charAt(0) );   // 'H'
        System.out.println(s.toUpperCase() );   // "HELLO WORLD"
        System.out.println(s.toLowerCase() );   // "hellow world"
        System.out.println(s.substring(0, 5) );   // "Hello"
        System.out.println(s.indexOf("World") );   // 6
        System.out.println(s.contains("Wor") );   // true
        System.out.println(s.replace("l", "L") );   // "HeLLo WorLd"
        System.out.println(s.split(" ") );   // ["Hello", "World"]

        String a = new String("java");
        String b = new String("java");

        System.out.println(a == b);        // false (compares memory addresses)
        System.out.println(a.equals(b));   // true  (compares content)

        StringBuilder sb =new StringBuilder();

        for (int i=0;i<=5;i++){
            sb.append(i).append("");
        }
        System.out.println(sb.toString());
        System.out.println(new StringBuilder("narahC").reverse());

        
        }
    }
