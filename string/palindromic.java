package string;

public class palindromic {
    public static void main(String[] args) {
        String str="abbd";
        int count=0;
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<=str.length();j++){
                //System.out.println(str.substring(i, j));
               String gtr= str.substring(i, j);
                int x=0;
                int y=gtr.length()-1;
                boolean isPalindrome=true;
                while(x<=y){
                    if(gtr.charAt(x)!=gtr.charAt(y)){
                        
                      isPalindrome=false;
                    }
                    x++;
                    y--;
                }
                if(isPalindrome){
                    count++;
                    System.out.println(gtr);
                }
                
            }
            
        }
        System.out.println(count);
    }
}
