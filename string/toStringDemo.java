package string;

public class toStringDemo {
   public static void main(String[] args) {
    StringBuilder str=new StringBuilder("Hello");
    StringBuffer str2=new StringBuffer("yash");
    str2.append("bollo");
    str.replace(0,1,"b");
    System.out.println(str);
    System.out.println(str.reverse());
    //System.out.println(str2);
   } 
}
