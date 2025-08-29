package Multithreading;
class Memo extends Thread {
   public void run(){
        int i=0;
        while(i<10){
            System.out.println("thread1" +i);
            i++;
        }
    }
}
class Demo extends Thread{
    public void run(){
        int i=0;
        while(i<10){
            System.out.println("thread2 "+i);
            i++;
        }
    }
}
public class Multi {
    public static void main(String[] args) {
        Memo t1=new Memo();
        Demo t2=new Demo();
         t1.start();
         t2.start();
    }
}
