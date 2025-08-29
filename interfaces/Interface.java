package interfaces;
interface Demo{
 void method(); 
    default void fun(){
        System.out.println("hello");
    } 
    static void gun(){
      System.out.println("in static method");
    }
}  
                         
interface demo1 {            
  abstract void method();  
} 

 class fun implements demo1 ,Demo{
    public void method(){
        System.out.println("in abstract method");
    }
    // public void method1(){
    //      System.out.println("in class fun");   
    //     }    
}

public class Interface  {
    public static void main(String[] args) {
      fun obj=new fun();
     // obj.method1();
      obj.method();  
      obj.fun();
      Demo.gun();
    }
}
//all methods in the interface are public ,static,final
//multiple inheritance can be achieved by implemeting interface
//there is no constructor
//don interface chya method same ahet pn tarihi te chalt becz tyala body nahi