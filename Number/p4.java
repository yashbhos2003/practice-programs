package Number;
 class RepetationCheck {
    public static void main(String[]args){
    int num=1232236272;
    int temp=num;
    int count=0;
      while(temp>0){
        int remainder=temp%10;
        if(remainder==2){
            count++;
      }
      temp=temp/10;
      }
      System.out.println(count);
    }
}
