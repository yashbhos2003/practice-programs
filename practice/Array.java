package practice;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter size of list:");
         int size=sc.nextInt();
         List<Integer> l=new ArrayList<Integer>(size);
          
         for(int i=0;i<size;i++){
            l.add(i,sc.nextInt());
         }
        System.out.println(l);
        int row=3;
        int col=2;
        int sum=0;
        
        int arr[][]=new int[row][col];
        System.out.println("Enter element: ");
        for(int i =0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        // for(int i =0;i<row;i++){
        //     for(int j=0;j<col;j++){               
        //         System.out.print(arr[i][j]+" ");
        //     }
        // }
        for(int i = 0; i < row; i++) {
           System.out.println(arr[i][1]);
           
           sum=sum+arr[i][1];
        }
        System.out.println("sum ="+sum);
        sc.close();
    }
}
