package collection;
import java.util.HashSet;
//import java.util.LinkedHashSet;
import java.util.Set;
public class HashSetDemo {
    public static void main(String[] args) {
        Set<Integer> s=new HashSet<Integer>();
        //LinkedHashSet<Integer> s=new LinkedHashSet<Integer>();//insertion order maintained
        s.add(10);
        s.add(20);
        s.add(30);
        s.add(40);
        s.add(10);//duplicate data does not add in set
        System.out.println(s);//insertion order is not maintained
        System.out.println(s.contains(100));
        //s.remove(10);
        System.out.println(s.isEmpty());
        System.out.println(s.size());
      //  s.clear();
    }
}
