package oops;
class demo{
    private demo(){
        System.out.println("in demo constructor");
    }
     static void copy(){
       // demo obj=new demo();
        System.out.println("in method copy"); 
    }
}


public class Privateconstructor {

    public static void main(String[] args) {
      // demo obj=new demo(); //demo constructor is not visible because this is private constructor
       demo.copy();
    }
}
