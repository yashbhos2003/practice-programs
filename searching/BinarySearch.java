package searching;
public class BinarySearch {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        int start=0;
        int end=arr.length-1;
        
        int search=7;

        while(start<=end){
            int mid= (start+end)/2;
            if(arr[mid]==search){
                System.out.println(arr[mid]+" at index "+mid);
                break;
            }
            if(arr[mid]>search){
                end=mid-1;
            }
            if(arr[mid]<search){
                start=mid+1;
            }

        }
    }
}
