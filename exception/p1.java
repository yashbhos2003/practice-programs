package exception;


public class p1 {
    static void checkFile()throws Exception{
        throw new Exception("exception occure");
    }
    public static void main(String[] args) throws Exception   {
        checkFile();
        int b=0;
        if(b==0){
            System.out.println(b);
            throw new Exception("zero");//must be last line of the block and can not run next code
            
        }
        System.out.println(b);
    }
}
