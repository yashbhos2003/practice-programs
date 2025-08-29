package Multithreading;
class Process1 extends Thread {
    public static synchronized void print(String name){
        for(int i=1;i<=10;i++){
            System.out.println(name);
        
    }
    }
   public void run(){            //override the run method of thread class
       print(getName()); 
    }
}
 class Process2 extends Thread {
    public void run(){
       Process1.print(getName()); 
    } 
}

public class thread{
public static void main(String[] args) throws InterruptedException {
  
    Process1 obj1=new Process1();
    Process2 obj2=new Process2();
    // obj1.setName("yash");
    // obj2.setName("Bhos");
    System.out.println(obj1.getName());
    System.out.println(obj2.getName());
    
    obj1.start();
   // Thread.sleep(2000);
    obj2.start();
     
}
}
