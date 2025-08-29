package practice;

public class thirdlargest {
   public static void main(String[] args) {
    
    int[] arr={4,4,7,8,9,0};
    int max=arr[0];

    

    for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
        }
    }
    
    //System.out.println(max);
    int secondmax=arr[0];
    for(int i=0;i<arr.length;i++){
        if(arr[i]>secondmax && arr[i]<max){
            secondmax=arr[i];
        }
    }
   // System.out.println(secondmax);
    int thirdmax=arr[0];
    for(int i=0;i<arr.length;i++){
        if(arr[i]>thirdmax && arr[i]<secondmax){
            thirdmax=arr[i];
        }
    }
    System.out.println(thirdmax);

   } 
}
