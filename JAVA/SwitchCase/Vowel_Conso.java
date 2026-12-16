public class Vowel_Conso {
    public static void main(String [] args){
        char ch='a';
/* 
        switch (ch) {
            case 'a':
                System.out.print("Vowel");                
                break;
            case 'e':
                System.out.print("Vowel");                
                break;
            case 'i':
                System.out.print("Vowel");                
                break;
            case 'o':
                System.out.print("Vowel");                
                break;
            case 'u':
                System.out.print("Vowel");                
                break;
                
                default:
                    System.out.print("Not a vowel");
                    break;
                    
                    */
                    
                    
                    switch (Character.toLowerCase(ch)) {
                        case 'a':
                        case 'e':
                        case 'i':
                        case 'o':
                        case 'u':
                            System.out.print("Vowel");                
                            break;
                        default:
                            System.out.print("Not a vowel");
                            break;
                }

            }
    }    

