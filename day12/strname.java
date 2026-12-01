
package day12;

public class strname {
    public static void main(String[] args) {
        String s="S Deva Dharshini";
        int l=s.length();
        int i=0;
        while(i<l){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
               ch=(char)(ch-32);
            }
            else if(ch>='A' && ch<='Z'){
                ch=(char)(ch+32);
            }
            System.out.print(ch);
            i++;

        }
         char[] c=s.toCharArray();
         for(char j:c){
             System.out.println(j+32);
         }
    }
    
}
