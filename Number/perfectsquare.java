package Number;
public class perfectsquare {
    static void ans( int num){
        for(int i=1;i<=Math.sqrt(num);i++){
                if(num%i==0){
                    if(i*i==num){
                    System.out.print(num+" ");
                    break;
                    }
                }
            }
    }

    public static void main(String[] args) {
        int arr[]={3,4,9,16,72,25,64,81,87,100,110};
       // int num=25;
        for(int j=0;j<arr.length;j++){
        // for(int i=1;i<arr[j]/2;i++){
        //     if(arr[j]%i==0){
        //         if(i*i==arr[j]){
        //         System.out.print(arr[j]+" ");
        //         break;
        //         }
        //     }
        // }
        int num=arr[j];
        ans(num);
        }
        
    }
}
