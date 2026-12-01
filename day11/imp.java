package day11;

interface mobile{
    abstract void voicecall();
}

class samsung implements mobile{

    void greet(){
        System.out.println("hi");
    }
   
    public void voicecall(){
        System.out.println("voice call");
    }
}

public class imp {
    public static void main(String[] args) {
     samsung ob=new samsung();
     //ob.voicecall();   
     ob.greet();
    }
    
}
