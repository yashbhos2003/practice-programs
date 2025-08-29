package string;
import java.io.*;
public class removeduplicate {
    public static void main(String[] args) throws IOException{
         StringBuffer str1=new StringBuffer("hello world");//string is immutable because when we can perform opertion on string
         //string can create new object therefore we can use string buffer as it is mutable
            StringBuffer str=str1;
          for(int i=0;i<str.length();i++){
            for(int j=i+1;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    str.setCharAt(j,'1');
                }
            }
            if(str.charAt(i)!='1'){
                System.out.print(str.charAt(i));
            }
          }
        // BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        // System.out.println("Enter string:");
        // String str=br.readLine();
        // try {
        //     System.out.println(str.charAt(-1)); 
        // } catch (Exception e) {
        //     
        //     System.out.println("invalid input");
        // }finally{
        //     System.out.println("in finally block");
        // }


        // for(int i=0;i<str.length();i++){
        //     boolean isDuplicate=false;
        //     for(int j=i-1;j>=0;j--){
        //         if(str.charAt(i)==str.charAt(j)){
        //             isDuplicate=true;
        //             break;
        //         }
        //     }
        //     if(!isDuplicate){
        //         System.out.print(str.charAt(i)+" ");
        //     }
        // }
       // br.close();
    }
}
