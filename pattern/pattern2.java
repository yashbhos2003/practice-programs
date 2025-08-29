package pattern;

public class pattern2 {
    public static void main(String[] args) {
        int size=3 ;
        for(int i=0;i<=size;i++){            
            for (int j = i; j < size; j++) { // Spaces
                System.out.print(" ");
            }
            for (int j = 1; j <= i + 1; j++) { // Stars
                System.out.print("*");
            }       
            System.out.println();
        }
    }
}
