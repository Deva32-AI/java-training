package day9;

class student{
    String name;
    int roll;
    int mark;

    void display(){
        System.out.println("name : "+name);
        System.out.println("roll : "+roll);
        System.out.println("mark : "+mark);
    }
}

public class stu {
    public static void main(String[] args) {
        student obj1=new student();
        //obj1.name="deva";
        obj1.roll=18;
        //obj1.mark=95;
        obj1.display();
        
    }
    
}
