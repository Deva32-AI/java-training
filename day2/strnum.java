package day2;

public class strnum {
    public static void main(String[] args) {
        int n=145;
        int temp=n;
        int sum=0;
        while(n>0){
            int rem=n%10;
            int fact=1;
            for(int i=1;i<=rem;i++){
                fact*=i;
            }
            sum+=fact;
            n=n/10;

        }
        if(temp==sum){
            System.out.println(temp+" strong number");
        }
        else{
            System.out.println(temp+" not a strong number");
        }
    }
    
}
