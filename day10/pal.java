package day10;

public class pal {
    public static void main(String[] args) {
        String s="aman";
        int l=s.length();
        int st=0;
        int en=l-1;
        boolean ans=true;
        while(st<en){
            if(s.charAt(st)!=s.charAt(en)){
                System.out.print("not a palindrome");
                ans=false;
                break;
            }
            st++;
            en--;
        }
        if(ans){
            System.out.print("palindrome");
        }
    }
    
}
