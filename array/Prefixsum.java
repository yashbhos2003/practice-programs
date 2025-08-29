package array;

public class Prefixsum {
    public static void main(String[] args) {
        int arr[]={2,3,4,5,6};
        int arr2[]=new int[arr.length];
        
        
        arr2[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            arr2[i]=arr[i-1]+arr[i];
            
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr2[i]);
        }

    }
}
