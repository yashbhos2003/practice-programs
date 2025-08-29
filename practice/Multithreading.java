package practice;

class thread1 implements Runnable{
        public void run(){         //method run is compulsory to override
            fun();
        }
        void fun(){
            for(int i=0;i<10;i++){
                System.out.println("in thread 1 ");
            }
        }
    }
    class thread2 implements Runnable{
        public void run(){
            fun();
        }
        void fun(){
            for(int i=0;i<10;i++){
                System.out.println("in thread 2 ");
            } 
        }
    }
    public class Multithreading {
    public static void main(String[] args) throws InterruptedException{
        thread1 t1=new thread1();
        thread2 t2=new thread2();
        Thread a=new Thread(t1);
        Thread b=new Thread(t2);
       
        a.start();
       // Thread.sleep(5000);
        b.start();
        
    }
}
