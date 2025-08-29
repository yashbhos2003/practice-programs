package practice;
import java.util.*;
public class HashMapDemo {
    public static void main(String[] args) {
        Map<Integer,String> mp=new TreeMap<Integer,String>();
        mp.put(2,"yash");
        mp.put(1,"pranav");
        mp.put(5,"rohit");
        mp.put(4,"onkar");
        mp.putIfAbsent(3,"bhavesh");
        
        System.out.println(mp);

       
    }
}
