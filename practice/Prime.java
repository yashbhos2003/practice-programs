package practice;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //int m=sc.nextInt();
        int n=sc.nextInt();

        int num=2;

        for(int i=2;i<n;i++){
            if(num%i==0){
                break;
            }
        }
        sc.close();
    }
}
