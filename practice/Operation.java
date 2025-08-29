package practice;
//import sort.Access;
 public class Operation {
    int x=10;
     Operation(int y){
       this.x=y;
        System.out.println("in constructor");
        System.out.println(y);

    }
    static{
        System.out.println("In static block");
    }
    
    int add(int a,int b){
        return a+b;
    }
    int sub(int a,int b){
        return a-b;
    }
    int mul(int a,int b){
        return a*b;
    }
    int div(int a,int b){
        return a/b;  
    }
}
    class Demo{
        private Demo(){
        System.out.println("In private constructor");
        }

         static void privateConstructorAccess(){
           // Demo obj=new Demo();           
            System.out.println("private constructor called by using static method");
        }
        int add(int a,int b){
            return(a+b);
        }
    }
    class Main{
    public static void main(String[] args) {
        //int a=4;
        //int b=5;
       Operation op=new Operation(20);
       int ans= op.sub(4,5);
       System.out.println(ans);
         Demo.privateConstructorAccess();
         
         //Access obj=new Access();
         //obj.Print();
    }
}
