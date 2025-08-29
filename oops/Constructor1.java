package oops;

public class Constructor1 {
     int x=10;
     int y=20;
     //this keyword used to differentiate between parameter and passed arguments
    Constructor1(int x,int y){
       // this.x=x;
       // this.y=y;
        System.out.println(x);
        System.out.println(y);
       
    }
    void f1(int x,int y){
        this.x=x;
        this.y=y;
    }

    void display(){
        System.out.println(x);
        System.out.println(y);
    }

    void demo(int x,int y){
        // x=70;
        // y=80;
         this.x=x;
         this.y=y;
        System.out.println(x);
        System.out.println(y);
    }
    public static void main(String[] args) {
      Constructor1 obj=new Constructor1(30,40);
     // System.out.println(x);  
     // System.out.println(y);
      //obj.display();
     // obj.f1(50,60);
      //obj.display();
      obj.demo(90,100);
    }
}
