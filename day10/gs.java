package day10;

class rec{
    private int length;
    private int width;
    int area;

    rec(int length,int width){
        area=length*width;
    }

    void display(){
        System.out.println(area);
    }
}

public class gs {
    public static void main(String[] args) {
        rec obj1=new rec(12,12);
        obj1.display();
    }
    
}
