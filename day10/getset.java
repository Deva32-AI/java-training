package day10;

class rec{
    private int length,width;

    // int getlength(){
    //     return length;
    // }

    // int getwidth(){
    //     return width;
    // }

    void setlength(int l){
        if(l<0){
            length=0;
        }
        else{
            length=l;
        }
    }

    void setwidth(int w){
        if(w<0){
            width=0;
        }
        else{
            width=w;
        }
    }

    void area(){
        System.out.print(length*width);
    }

}

public class getset {
    public static void main(String[] args) {
        rec ob=new rec();
        ob.setlength(2);
        ob.setwidth(3);
        ob.area();
        
    }
    
}
