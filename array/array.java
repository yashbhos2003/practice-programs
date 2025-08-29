package array;
import java.util.*;

class Array {
    static int lastOccurence(int[]arr,int x){
        int lastindex=-1;
      for(int i=0;i<arr.length;i++){
       if(arr[i]==x){
        lastindex=i;
       } 
      }
      return lastindex;
    }

    static boolean isSorted(int[] arr){
        boolean check=true;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
                check=false;
                break;
            }
        }
        return check;
    }

   
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of an array:");
        int size=sc.nextInt();

        int arr[]=new int[size];
        System.out.println("enter "+size+" element:");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
 
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
      //  System.out.println("enter search element:");
      // int x=sc.nextInt();
      // System.out.println(Array.lastOccurence(arr, x));
       System.out.println(isSorted(arr));
       sc.close();
    }
}
