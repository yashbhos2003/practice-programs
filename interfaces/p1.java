package interfaces;

 interface car {
       void  stop();
      abstract void moveforward();
      default  void fun(){
        System.out.println("In fun");
      }
     public static void run(){
         System.out.println("In run");
      }
      static int x=10;
}
class hyundai implements car{
    public void stop(){
        System.out.println("stop implements");
        }
    public void moveforward(){
        System.out.println("moveforward implements");
        }
        void drive(){
            System.out.println("drive implements");
        }
        
}

class Main{
    public static void main(String[] args) {
        hyundai obj=new hyundai();
        
        obj.stop();
        obj.moveforward();
        obj.drive();
       car.run();
       obj.fun();
        
    }
}
