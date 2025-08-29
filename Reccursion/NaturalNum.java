package Reccursion;

public class NaturalNum {
    static void naturalNum(int n){
        if(n==1){  //base case
            System.out.println(1);
            return;
        }
        System.out.println(n);//decreasing order
        naturalNum(n-1); //recursive work
        System.out.println(n);//self work     //increasing order

    }
    public static void main(String[] args) {
        int n=6;
        naturalNum(n);
    }
}
