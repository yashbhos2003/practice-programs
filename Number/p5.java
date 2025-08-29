package Number;
class Arrayss{
    void makearray(){
        int arr[]=new int[5];
        arr[0]=1;
        arr[1]=2;
        arr[2]=3;
        arr[3]=4;
        arr[4]=5;
       System.out.println(arr[0]); 
       System.out.println(arr[1]); 
       System.out.println(arr[2]); 
       System.out.println("length of an array"+arr.length);
    }
    void Multidimentionalarray(){
        int arr[][]=new int[4][4];
        arr[0][0]=1;
        arr[0][1]=2;
        arr[0][2]=3;
        arr[0][3]=4;
        arr[1][0]=5;
        arr[1][1]=6;
        arr[1][2]=7;
        arr[1][3]=8;
    System.out.println(arr[0][0]); 
    System.out.println(arr[1][1]); 
    System.out.println(arr[0][3]);  
    System.out.println(arr[1][3]); 
    System.out.println("length of an array"+arr.length);   
    }
    void maxElement(){
        int arr[]=new int[5];
        arr[0]=8;
        arr[1]=2;
        arr[2]=3;
        arr[3]=4;
        arr[4]=5;
        int max=arr[0];
        for(int i=0;i<5;i++){
            if(max<=arr[i]){
                max=arr[i];
            }
            
        } 
        System.out.println(max);  
    }
    
}
class Main{
    public static void main(String[] args) {
        Arrayss obj=new Arrayss();
       // obj.makearray();
        //obj.Multidimentionalarray();
        obj.maxElement();
       }
}
