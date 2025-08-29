package string;

public class Remove {
    static void sumNumInString(String str2){
        int sum=0;
        for(int i=0;i<str2.length();i++){
          
            sum=sum+str2.charAt(i)-'0'; /*ascii value of zero is 48,ascci value of 1 is 49 
        subtract this valuues and we get result 1 in integer value*/
        }
        System.out.println(sum);
    }
   public static void main(String[] args) {
     String str=new String("hello from yash");
     String str2="123456";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=' '){
                System.out.print(str.charAt(i));
            }
        }
        System.out.println();
       sumNumInString(str2);
   } 
}
