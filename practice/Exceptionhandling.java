package practice;

public class Exceptionhandling {
    public static void main(String[] args){
        int a=10;
        int b=0;
        // if(b==0){
        //     throw new ArithmeticException("number is zero");
        // } 
        try{
            int c=a/b;
            System.out.println(c);
        }catch(ArithmeticException ae){
            System.out.println("number is zero");
        }
        finally{
            System.out.println("program executed");
        }; 
              
    }
}
