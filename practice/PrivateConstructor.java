package practice;

public class PrivateConstructor {
   private PrivateConstructor(){

    }
    void m1(){
        System.out.println("in m1");
    }
    static void visible(){
        PrivateConstructor obj=new PrivateConstructor(); 
        obj.m1(); 
    }
}
 class Constructor{
     void m2(){
        System.out.println("in m2");
    }
    public static void main(String[] args) {
        String str="shashi";
        int arr[]={1,2,3};
      PrivateConstructor.visible();
      int x=10;
      Constructor obj=new Constructor();
      System.out.println(System.identityHashCode(x));
      System.out.println(System.identityHashCode(obj));
      System.out.println(System.identityHashCode(str));
      System.out.println(System.identityHashCode(arr));
      System.out.println(arr);//this not print the address
      //If two objects are equal (equals() returns true), they must have the same hashCode().
    }
}
