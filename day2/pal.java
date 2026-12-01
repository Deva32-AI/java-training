package day2;

public class pal {
    public static void main(String[] args) {
        int n=100;
        int a=n;
        int rev=0;
        while(n>0){
            int rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        System.out.print(rev);
        if(a==rev){
            System.out.println(a+" is a palindrome.");
        }
        else{
            System.out.println(a+" is not a palindrome.");
        }
    }
    
}
