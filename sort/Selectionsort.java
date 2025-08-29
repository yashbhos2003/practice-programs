package sort;

public class Selectionsort {
   static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }       
    }

    static void selectionSort(int[]arr){
        for(int i=0;i<arr.length-1;i++){
            int mineleindex=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[mineleindex]){
                    mineleindex=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[mineleindex];
            arr[mineleindex]=temp;
        }  
        printArray(arr);     
    }
    public static void main(String[] args) {
        int arr[]={1,7,5,9,4,6,2,3,8};

        selectionSort(arr);        
    }                 
}
