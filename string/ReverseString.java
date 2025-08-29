package string;

public class ReverseString {
    public static void main(String[] args) {
        // StringBuffer str=new StringBuffer("core2web");
        // str.reverse();
        // System.out.println(str);
        String str="core2web"; 
       // String str2="";
        System.out.println(System.identityHashCode(str));
        for(int i=str.length()-1;i>=0;i--){
           // str2=str2+str.charAt(i);
           System.out.print(str.charAt(i));
           
        }
       // System.out.println(str2);
        
        //System.out.println(System.identityHashCode(str2));
        
    }

}
