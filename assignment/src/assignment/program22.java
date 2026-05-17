package assignment;

class MyThread1 extends Thread {         //p22   
    
    
    @Override
    public void run() {
        System.out.println("New thread is running using 'extends Thread'.");
    }
}

public class program22 {
	public static void main(String[] args) {
        
        MyThread1 t1 = new MyThread1();

        
        t1.start();
        
        System.out.println("Main thread continues to run...");
    }
}


