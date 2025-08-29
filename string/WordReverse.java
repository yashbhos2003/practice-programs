package string;
public class WordReverse {
    public static void main(String[] args) {
        String str="pranav bhujbal";
      //  StringBuilder sb=new StringBuilder(str);
    //     for(int i=str.length()-1;i>=0;i--){
    //         System.out.print(str.charAt(i));
    //     }
    //     System.out.println();
    //    System.out.println(sb.reverse()); 

        // for(int i=str.indexOf(" ")+1;i<str.length();i++){
        //     System.out.print(str.charAt(i));
        // }
        // System.out.print(" ");
        // for(int i=0;i<str.indexOf(" ");i++){
        //     System.out.print(str.charAt(i));
        // }

    //    System.out.print( str.substring(str.indexOf(" ")+1, str.length()));
    //    System.out.print(" ");
    //    System.out.println(str.substring(0, str.indexOf(" ")));

       System.out.println(str.substring(str.indexOf(" ")+1, str.length())+" "+str.substring(0, str.indexOf(" ")));
    }
}
