package Number;
class ReverseNum {
    public static void main(String[]args){
        int num=3456;
        int i=num;
        int reversenum=0;
        while(i>0){
         int remainder=i%10;
         reversenum=reversenum*10+remainder;
         i=i/10;
        }
        System.out.println(reversenum);
    }
    
}
