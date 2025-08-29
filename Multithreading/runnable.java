package Multithreading;
class Proces1 implements Runnable{
   public void run(){
        for(int i=1;i<=10;i++){
            System.out.println("Process1:"+i);
        }
    }
}
class Proces2 implements Runnable{
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println("Process2:"+i);
        }
    }
}
public class runnable {
    public static void main(String[] args) throws InterruptedException{
        Proces1 p1=new Proces1();
        Proces2 p2=new Proces2();
        Thread t1=new Thread(p1);
        Thread t2=new Thread(p2);
        t1.start();
        Thread.sleep(5000);
        t2.start();

    }

}
