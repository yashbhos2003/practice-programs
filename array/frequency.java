package array;

public class frequency {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,2,3,5,1,3 };
        int freq[]=new int[20];
        for(int i=0;i<arr.length;i++){      
          freq[arr[i]]= freq[arr[i]]+1;                     
        }
        for(int i=0;i<arr.length;i++){            
            if(freq[i]!=0){
                System.out.println("frequency of "+i+"is"+freq[i]);
            }
        }        
    }
}

