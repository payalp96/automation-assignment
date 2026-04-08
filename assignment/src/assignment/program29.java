package assignment;                                    //p29

abstract class Parent {
    
    abstract void message();
}

class FirstSubclass extends Parent {
    @Override
    void message() {
        System.out.println("This is first subclass");
    }
}
class SecondSubclass extends Parent {
    @Override
    void message() {
        System.out.println("This is second subclass");
    }
}

public class program29 {
	public static void main(String[] args) {
        
        FirstSubclass first = new FirstSubclass();
        first.message();

        
        SecondSubclass second = new SecondSubclass();
        second.message();
    }
}


