package array;

public class Duplicateinplace {
    static int[] Disticntarr(int[] arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    arr[j]=0;
                    //count++;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
           // System.out.print(arr[i]+" ");
            if(arr[i]!=0){
                count++;
            }
        }
        //System.out.println(arr.length+"arr.length");
        //System.out.println(count+"count");
       // int returnarraylen=arr.length-count;
       // System.out.println(returnarraylen+" arraylength");
        int []returnarray =new int[count];
            int ind=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
            returnarray[ind]=arr[i];
            ind++;
        }
        }
        // for(int i=0;i<returnarray.length;i++){
        //     System.out.println(returnarray[i]);
        // }
        return returnarray;
    }
    public static void main(String[] args) {
        int arr[]={2,3,4,5,4,6,3,7,2,8,9,7,5,1};

        int[] result=Disticntarr(arr);

        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }
    }
}