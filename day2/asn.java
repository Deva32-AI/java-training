package day2;

public class asn {
    public static void main(String[] args) {
        int n=153;
        int a=n;
        int sum=0;
        while(n>0){
            int rem=n%10;
            sum+=rem*rem*rem;
            n=n/10;
        }
        if(a==sum){
            System.out.println("Armstrong num");
        }
        else{
            System.out.println("not a armstrong num");
        }
    }
    
}
