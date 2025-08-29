package array;

public class subarray {
    static void maxInSubArray(int i,int j ,int arr[]){              
          int max=arr[i];      
          for(int x=i;x<=j;x++){            
            if(arr[x]>max){
                max=arr[x];
            }            
          }      
          System.out.print("max="+max+" ");
    }
    static void subarrayDispaly(int i,int j ,int arr[]){
        for(int x=i;x<=j;x++){
            System.out.print(arr[x]+" ");
          }
    }

    public static void main(String[] args) {
        int arr[]={1,4,7,7,6,8};

        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(j-i==2){               
                maxInSubArray(i, j, arr);
                System.out.println();
                }
                // subarrayDispaly(i, j, arr);
                // System.out.println();
            }
            System.out.println();
        }
    }
}
