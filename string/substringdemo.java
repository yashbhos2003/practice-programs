package string;

public class substringdemo {
    public static void main(String[] args) {
        String str="yashbhos";
        int s=str.length();
        for(int i=0;i<s;i++){
            for(int j=i;j<=s;j++){
                System.out.print(str.substring(i, j)+" ");
            } 
        }
        
    }
}
