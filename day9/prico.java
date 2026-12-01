package day9;

class student{
    private String name;

    void display(String name){
        this.name=name;
        System.out.print(name);
    }

    void show(){
        System.out.println(name);
    }
}

public class prico {
    public static void main(String[] args) {
        student obj=new student();
        obj.display("deva");
        obj.show();
        
    }
    
}
