package array;
 class Array1 {
    void minElement(int arr[]){
      int min= arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(min);
    }
    static void maxElement(int arr[]){
        int max= arr[0];
          for(int i=0;i<arr.length;i++){
              if(arr[i]>max){
                  max=arr[i];
              }
          }
          System.out.println(max);
      }

      void secondMax(int[]arr){
        int max= arr[0];
          for(int i=0;i<arr.length;i++){
              if(arr[i]>max){
                  max=arr[i];
              }
          }
        int secondmax=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<max && arr[i]>=secondmax){
                secondmax=arr[i];
            }
      }
      System.out.println(secondmax);
    }

   static int firstRepeat(int [] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                   return arr[i];
                }
            }
        }
        return -1;
    }

    static int lastRepeat(int [] arr){
        int ans=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    ans= arr[i];                   
                }
            }              
        }
         return ans; 
    }
  public static void main(String[] args) {
    int arr[]={6,3,9,3,1,7,9,1};
    // Array obj=new Array();
    // obj.minElement(arr);
    // maxElement(arr);
    // obj.secondMax(arr);
    System.out.println(lastRepeat(arr));
    System.out.println(firstRepeat(arr));
  }  
}
