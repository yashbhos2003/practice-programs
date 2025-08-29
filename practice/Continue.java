package practice;

public class Continue {
    public static void main(String[] args) {
        for(int i=1;i<=20;i++){
            if(i%3==0 && i%6==0){
                continue;           //skip validation and continue in loop here 6,12,18 are fit into if condition
                                    //they  skip to print  if condition and program flow continue   
            }
            System.out.println(i);
        }
    }
}
