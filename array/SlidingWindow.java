package array;

public class SlidingWindow {
    static void printArray(int []arr,int i,int j,int sum){
        for(int x=i;x<=j;x++){   
            System.out.print(arr[x]);     //print all subarrays
        }
        System.out.println(" "+sum);
    }
    public static void main(String []args){    
         int arr[]={1,2,3,4,5};
        int maxsum=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum=sum+arr[j];
                if(sum==15){      //dsa pb maxsumsubarray=k
                printArray(arr, i, j,sum);
                }
                System.out.println();
            }
            System.out.println();
            if(sum>maxsum){
                maxsum=sum;
            }
        }
        System.out.println(maxsum);  //maximum sum in subarray
    }
}
