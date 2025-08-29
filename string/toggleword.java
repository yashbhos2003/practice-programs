package string;

public class toggleword {
    public static void main(String[] args) {
        
        String str="yash BHOS12";
        String str2="";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)>=97 && str.charAt(i)<=123){
                str2=(char)(str.charAt(i)-32)+"";
            }else if(str.charAt(i)>=65 && str.charAt(i)<=91){
                str2=(char)(str.charAt(i)+32)+"";
            }else if(str.charAt(i)== ' '){
                str2=" ";
            }else{
                str2=str.charAt(i)+"";
            }
            System.out.print(str2);
        }
        
    }
}
