package string;

public class palindrome {
    public static void main(String[] args) {
        String str="abcdcbaq";

        int i=0,j=str.length()-1;
        boolean palindrome=false;
        while(i<j){
            if(str.charAt(i)==str.charAt(j)){
              palindrome=true  ;
            }
            i++;
            j--;
        }
        if(palindrome){
            System.out.println("string is palindrome");
        }else{
            System.out.println("not palindrome");
        }
    }
}
