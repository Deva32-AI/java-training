package day3;

public class fre {
    public static void main(String[] args) {
        int n=123343;
        int count=0;
        int d=2;
        while(n>0){
            int rem=n%10;
            if(rem==d){
                count++;
            }
            n=n/10;
        }
        System.out.print(count);
    }
    
}
