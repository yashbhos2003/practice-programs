package exception;

public class Hashcode {
    public static void main(String[] args) {
        String str="shashi";
        String str2=new String("shashi");
        System.out.println(str.hashCode());
        System.out.println(System.identityHashCode(str2));
        
       
    }
}
