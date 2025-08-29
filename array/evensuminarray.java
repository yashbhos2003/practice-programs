package array;
import java.util.*;
public class evensuminarray {
    static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
            
        }
    }
    public static void main(String[] args) {
        int evensum=0;
        int oddsum=0;
        Scanner sc =new Scanner(System.in);

        System.out.println("enter size of element:");
        int size=sc.nextInt();

        int arr[]=new int[size];
        System.out.println("enter "+size+" elements:");
        for(int i=0;i<size;i++){
           arr[i]=sc.nextInt(); 
        }

        sc.close();
        for(int i=0;i<size;i++){
            if(arr[i]%2==0){
                evensum+=arr[i];
            }else{
                oddsum+=arr[i];
            }
        }
        printArray(arr);
        System.out.println();
        System.out.println("evensum in an array: "+evensum);
        System.out.println("oddsum in an array: "+oddsum);
    }
}
