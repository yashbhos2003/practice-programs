package oops;

 class Parent {
    static int x=10;
    static void run(){
        System.out.println("in static run-parent");
    }
   void fun(){
    System.out.println("in parent ");
   }
}
class Child extends Parent{
  void fun(){
    System.out.println("in child");
  }
}

class MethodOverriding{
    public static void main(String[] args) {
      Child obj=new Child();
      obj.fun();  
      obj.fun();
      System.out.println(Child.x);
      Child.run();
      Parent p=new Parent();
     // p.run();
      p.fun();
    }
}
