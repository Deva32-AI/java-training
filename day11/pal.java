package day11;

public class pal {
    public static void main(String[] args) {
        String s="amma";
        int l=s.length();
        int st=0;
        int en=l-1;
        
        while(st<en){
            if(s.charAt(st)!=s.charAt(en)){
                System.out.print("not a palindrome");
                return;
            }
            st++;
            en--;
        }
        
            System.out.print("palindrome");
        
    }
    
}
