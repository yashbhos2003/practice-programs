package practice;
import java.util.*;
public class Direction {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter number of input: ");
       int n=sc.nextInt();
       sc.nextLine();
       while(n-->0){
        System.out.println("Enter the directions: ");
        String s=sc.nextLine();
        int x=0,y=0;
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)=='u'){
                    y++;
                }else if(s.charAt(i)=='d'){
                    y--;
                }else if(s.charAt(i)=='r'){
                    x++;
                }else if(s.charAt(i)=='l'){
                    x--;
                }
            }
            System.out.println(x+" "+y);
       } 
       sc.close();      
    }    
}
