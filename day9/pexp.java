package day9;



public class pexp {
    public static void main(String[] args) {
        String s="12.3";
        try{
            double n=Double.parseDouble(s);
             System.out.println(n);
        }
        catch(NumberFormatException e){
            System.out.println(e);
        }
       
        
    }
    
}
