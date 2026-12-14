public class ArrayString{
    public static void main(String[] args){
        String s = "Hello World";

        System.out.println(s.length() );   // 11
        System.out.println(s.charAt(0) );   // 'H'
        System.out.println(s.toUpperCase() );   // "HELLO WORLD"
        System.out.println(s.substring(0, 5) );   // "Hello"
        System.out.println(s.indexOf("World") );   // 6
        System.out.println(s.contains("Wor") );   // true
        System.out.println(s.replace("l", "L") );   // "HeLLo WorLd"
        System.out.println(s.split(" ") );   // ["Hello", "World"]
        
        }
    }
