package day13;

public class revword {
    public static void main(String[] args) {
        String s="hi dear";
        String r="";
        String[] word=s.split(" ");
        for(String i:word){
            r=i+" "+r;
        }
        System.out.println(r);
    }
    
}
