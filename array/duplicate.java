package array;

public class duplicate {
    public static void main(String[] args) {
        int temp[]={1,2,3,2,4,5,4,3,5,1,1,3};
        int[] arr=temp;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    arr[j]=-1;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=-1){
             System.out.print(arr[i]+" ");
            }
            
        }
    }
}
