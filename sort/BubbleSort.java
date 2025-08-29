package sort;

public class BubbleSort {
    static void printArray(int n,int[]arr){
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }

    static void bubbleSort(int[]arr,int n){
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }          
        }
    }

    static void kthLargest(int arr[],int n){
        int k=2;
        //correct way to bubble sort
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }          
        }
        System.out.println(arr[n-k]);
    }
    public static void main(String[] args) {
        int arr[]={2,1,10,4,7,5,8,3,9};
            int n=arr.length;
       // bubbleSort(arr, n);
        ///printArray(n,arr); 
        kthLargest(arr, n);
    }
    
}
