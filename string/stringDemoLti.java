package string;
 class stringDemoLti {
    public static void main(String[] args) {
        String str="onkar ithape";
        System.out.print((char)(str.charAt(0)-32));
        System.out.print(' ');
        System.out.print((char)(str.charAt(str.indexOf(' ')+1)-32));
        for(int i=str.indexOf(' ')+2;i<str.length();i++){
            System.out.print(str.charAt(i));          
      }
     
    }
}
