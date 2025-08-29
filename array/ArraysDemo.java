package array;
import java.util.Arrays;
public class ArraysDemo {
    public static void main(String[] args) {
        int arr[]={2,5,8,7,4,9,6,3};
        

        Arrays.sort(arr);
        for(int i:arr){
            System.out.print(i+" ");
        }
        int index=Arrays.binarySearch(arr,6);//sorted array required
        System.out.println("element 6 is found at index"+index);
    }
}
