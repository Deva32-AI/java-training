package day6;

public class ascii {
    public static void main(String[] args) {
        String name="deva dharshini";
       
        for(int i=0;i<name.length();i++){
            char ch=name.charAt(i);
            if(ch!=' '){
            if(ch>=97 && ch<=122){
                ch=(char)(ch-32);
            }
        }
            System.out.print(ch);
        
        }
        
    }
}
