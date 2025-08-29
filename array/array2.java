package array;
class Arraye {
    static void distinctElement( int[] arr){
          for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                arr[i]=-1;
                arr[j]=-1;
            }
        }
      }
      for(int i=0;i<arr.length;i++){        
        if(arr[i]!=-1){           
          System.out.println(arr[i]); 
        }
      }
          
    }
    public static void main(String []args){
      int arr[]={1,2,3,4,2,1,3};
      distinctElement(arr);
    //   for(int i=0;i<arr.length;i++){
    //     for(int j=i+1;j<arr.length;j++){
    //         if(arr[i]==arr[j]){
    //             arr[i]=-1;
    //             arr[j]=-1;
    //         }

    //     }
    //   }
    //   for(int i=0;i<arr.length;i++){
    //     //System.out.println(arr[i]);
    //     if(arr[i]!=-1){
    //         System.out.println(arr[i]);
    //     }

    //   }
    
    }
}
