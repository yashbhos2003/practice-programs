package array;
public class MissingArray {
    

        public static void main(String[] args) {
           
            int[] arr = {1,2,3,4,5,7};  // Missing element is 4
            int n = 7; 
            int expectedSum = (n * (n + 1)) / 2;
    
            // Calculate the actual sum of the elements in the array
            int actualSum = 0;
            for (int i = 0; i < arr.length; i++) {
                actualSum += arr[i];
            }
    
            // The missing element is the difference between the expected sum and actual sum
            int missingElement = expectedSum - actualSum;
    
            // Print the missing element
            System.out.println("The missing element is: " + missingElement);
        }
    }
    

