package array;

public class decreasing {
    static void decreasingArray(int arr[]){
       int n=arr.length;
       int ans[]=new int[n];
       ans[0]=arr[0];
       for(int i=1;i<n;i++){
            ans[i]=ans[i-1]+arr[i];
       }                     
       // System.out.println(ans[4]-ans[1]);
        for(int i=1;i<n;i++){
            if(ans[i]==(ans[n-1]-ans[i])){
                System.out.println("true");
            }else{
                System.out.println("false");
            }
           // System.out.print(ans[i]+" ");
        }
    }
    
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        decreasingArray(arr);
    }
}
