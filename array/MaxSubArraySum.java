package array;

import java.util.ArrayList;

public class MaxSubArraySum {       
    static int maxSumSubArray(int i,int j,int arr[]){
        int maxsum=0; 
        int sum=0;      
        for(int x=i;x<=j;x++){
            maxsum+=arr[x];
        }
        if(sum<maxsum){
            sum=maxsum;
        } 
        return sum;              
    }
    public static void main(String[] args) {
        int arr[]={-1,2,3,4,5};
        ArrayList<Integer> al=new ArrayList<>(5);      
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
              al.add( maxSumSubArray(i,j,arr));              
            }          
        }   
            System.out.println(al);
            int maxele=al.get(0);            
            for(int i=0;i<al.size();i++){
                if(al.get(i)>maxele){
                    maxele=al.get(i);
                }
            }
            System.out.println("maxsum "+maxele);
    }
}
