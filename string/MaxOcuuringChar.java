package string;

public class MaxOcuuringChar {
    public static void main(String[] args) {
    //     StringBuffer str=new StringBuffer("abscbbsafsdanb");
    //    // StringBuffer str2;
    //    int maxcount=0;
    //     for(int i=0;i<str.length();i++){
    //         int count=1;
            
    //         for(int j=i+1;j<str.length();j++){
    //             if(str.charAt(i)==str.charAt(j)){
    //                  str.setCharAt(j, '0');
    //                 count++;                    
    //             }                               
    //         }                    
    //         if(str.charAt(i)!='0'){
    //        // System.out.println(str.charAt(i)+ " "+count);
    //         if(count>maxcount){
    //             maxcount=count;
    //         }
    //         if(count==maxcount){
    //             System.out.println(str.charAt(i)+ " "+count);
    //         }
    //         }
    //     }
    //     System.out.println(maxcount);

    String str="abscbbsafsdanb";

    int freq[]=new int[256];
        //int maxfreq=0;
    for(int i=0;i<str.length();i++){
        freq[str.charAt(i)]++;
    }
    // for(int i=0;i<str.length();i++){
    //     if(freq[str.charAt(i)]>maxfreq){
    //         maxfreq=freq[i];
    //     }
    //     System.out.println(maxfreq);
    // }
    
        
    int i = 0;
        while (i < freq.length) {            
            if (freq[i] > 0 ) {
                System.out.println((char) i + ": " + freq[i]);
            }
            i++;
        }
    }
}
