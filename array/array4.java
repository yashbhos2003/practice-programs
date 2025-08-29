package array;
 class Array4 {
    static void swapNum(int a,int b){
        //int temp=0;
        
        int temp=a;
        a=b;
        b=temp;
        System.out.println(a);
        System.out.println(b);
    }
    static void swapnumwithouttemp(int a,int b){
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("a= "+a);
        System.out.println("b= "+b);

    }
    static void reverseArray(int arr[]){
        int temp=0;
        int n=arr.length;
        for(int i=0;i<n/2;i++){
            temp=arr[i];
            arr[i]=arr[n-1-i];
            arr[n-1-i]=temp;

        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        int a=5;
        int b=7;
       //swapNum(a,b);
       swapnumwithouttemp(a, b);
      reverseArray(arr);
        
    }
}
