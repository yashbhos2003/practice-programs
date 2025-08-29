package collection;

import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<Integer,String> hm=new HashMap<Integer,String>(); //key%11 hashtable
        //LinkedHashMap<Integer,String> hm=new LinkedHashMap<Integer,String>(); //insertion preserve
        //Map<Integer,String> hm=new TreeMap<Integer,String>(); // 
        hm.put(12,"yash");
        hm.put(15,"pranav");
        hm.put(16,"rohit");
        hm.put(14,"onkar");
        hm.putIfAbsent(13,"bhavesh");
        
        System.out.println(hm);

    }
}//key should be unique in this map,first value is key
/*11 size hashtable can be created the value can be stored as key%11 in the hashtable
therefore value of 1 to 9 print in asending order
execution order in same key is rigth to left
*/