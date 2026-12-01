package day11;

abstract class mobile{
    abstract void touch();

    void voicecall(){
        System.out.print("voice call using keypad");
    }
}

class samsung extends mobile{
    void touch(){
        System.out.print("touch screen");
    }

    @Override
    void voicecall(){
        System.out.println("voice call using touch");
    }
}

public class abs {
    public static void main(String[] args) {
        samsung ob=new samsung();
        ob.voicecall();
        ob.touch();

        
    }
    
}
