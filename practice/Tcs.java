package practice;
import java.util.Scanner;
public class Tcs {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);        
        System.out.println("enter number of input:");
        int n=sc.nextInt();
            sc.nextLine();
        for(int i=0;i<n;i++){
            System.out.println("enter the pin:");
            String pin=sc.nextLine();                            
            int sum=0;
            for(int j=0;j<pin.length();j++){
                sum=sum+pin.charAt(j)-'0'; 
            }   
            System.out.println(sum+"sum");         
            if(sum%4==0){
                System.out.println("open");
            }else{
                System.out.println("closed");
            }
        }
        sc.close();
    }
}


//  class SecureLockSystem {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);       
//         int T = scanner.nextInt();  // Read the number of test cases
//         scanner.nextLine();  // Consume the newline      
//         for (int i = 0; i < T; i++) {
//             String PIN = scanner.nextLine();  // Read the PIN as a string
//             int sum = 0;
//             // Calculate sum of digits without getNumericValue()
//             for (int j = 0; j < PIN.length(); j++) {
//                 sum += PIN.charAt(j) - '0';  // Convert character to integer
//             }
//             System.out.println("sum "+sum);
//             // Check divisibility by 4
//             if (sum % 4 == 0) {
//                 System.out.println("OPEN");
//             } else {
//                 System.out.println("LOCKED");
//             }
//         }        
//         scanner.close();
//     }
// }
