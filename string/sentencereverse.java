package string;

public class sentencereverse {
    public static void main(String[] args) {
        String str="I am a online educator";
        String ans="";
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=' '){
                sb.append(str.charAt(i));

            }else{
               sb.reverse();
                 ans+=sb;
                 ans+=" ";
                 sb.delete(0, sb.length());
                
            }
        }
        System.out.println(ans+sb.reverse());
                
    }
}
