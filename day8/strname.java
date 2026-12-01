package day8;

public class strname {
    public static void main(String[] args) {
        String s="deva dharshini";
        int l=s.length();
        int i=0;
        while(i<l){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
               ch=(char)(ch-32);
            }
            System.out.print(ch);
            i++;

        }
    }
    
}
