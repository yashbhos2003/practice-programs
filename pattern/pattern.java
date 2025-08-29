package pattern;
class Pattern{
public static void main(String[] args) {
    char ch='A';
    for(int i=0;i<=10;i++){
        if(i%2==0){
            System.out.println(ch);           
        }else{
            System.out.println((char) (ch+32));
        }
        ch++;
    }
}
}
