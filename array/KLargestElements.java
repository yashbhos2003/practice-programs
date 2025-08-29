package array;
import java.util.Arrays;

public class KLargestElements {

    public static void printKLargest(int[] arr, int K) {
        // Sort the array in descending order
        Arrays.sort(arr);
        
        // Print the first K elements (largest)
        System.out.println("The " + K + " largest elements are: ");
        for (int i = 0; i <= arr.length-1 - K; i++) {
            System.out.println(arr[i] + " ");
        }
        
        
    }

    public static void main(String[] args) {
        // Example array
        int[] arr = {12, 5, 787, 1, 23, 56, 12, 23};
        int K = 4;
        
        // Call the function to print K largest elements
        printKLargest(arr, K);
    }
}
