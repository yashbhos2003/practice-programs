package practice;
public class cognizant {
   public static void main(String[] args) {
    String str="v@ik1a*s cho#udh#ar%y$";

    for(int i=0;i<str.length();i++){
        if(str.charAt(i)>=65 && str.charAt(i)<=123 || str.charAt(i)==' '){
            System.out.print(str.charAt(i));
        }            
    }
   } 
}
