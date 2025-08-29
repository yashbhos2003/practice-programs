package practice;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
public class SecretMessageDecoder {
    public static void main(String[] args) {
        Map<Character,Integer> hm=new TreeMap<>();
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        while(n-->0){
            String st=sc.nextLine();
            StringBuilder str=new StringBuilder(st);
            for(int i=0;i<str.length();i++){
                int count=1;
                for(int j=i+1;j<str.length();j++){
                    if(str.charAt(i)==str.charAt(j)){
                        count++;
                        str.setCharAt(j, '0');
                    }
                }               
                if(str.charAt(i)!='0'){
                System.out.print(str.charAt(i)+":"+count+" ");
                System.out.println();
                hm.put(str.charAt(i), count);
                }
            }
            System.out.println(hm);
        }
        sc.close();
    }
}
