package pattern;

public class pattern4 {
    public static void main(String[] args) {
        int n=4;
        int num=1;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print(num++ +" ");
            }
            System.out.println();
        }
    }
}
