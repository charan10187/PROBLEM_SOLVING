public class loops {
    public static void main(String [] args){
        
        for(int i=1;i<=10;i++){
            System.out.println(i);
        }

        for(int i=10;i>=1;i--){
            System.out.println(i);
        }

        for(int i=1;i<=20;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
        
        int total=0;
        for(int i=1;i<=10;i++){
            total=total+i;
        }
        System.out.println(total);
        
    }
}


