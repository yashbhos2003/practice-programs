package array;

public class distinctsum {
    void firstApproach(int[] arr,int n){
        int sum=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    arr[j]=0;                    
                }                 
            }
            sum=sum+arr[i];
        }
        System.out.println(sum);
    }

    void secondApproach(int[] arr,int n){
        int totalsum=0;
       int repeatedsum=0;
        for(int i=0;i<n;i++){
            totalsum+=arr[i];    
        }
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    repeatedsum+=arr[i];
                }
            }                 
        }
        System.out.println(totalsum-repeatedsum);
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,4,2,6,1,6,5};
          int n= arr.length;
         distinctsum obj=new distinctsum();
         obj.firstApproach(arr,n);
         obj.secondApproach(arr, n);
    }
}
