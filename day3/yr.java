package day3;

public class yr {
    public static void main(String[] args) {
        int n=2007;
        int result=0;
        int place=1;
        while(n>0){
            int r=n%10;
            if(r==0){
                r=1;
            }
            result+=r*place;
            place*=10;
            n/=10;


        }
        System.out.println(result);
    }
    
}
