package collection;
import java.util.ArrayList;
import java.util.Collections;
public class ReverseArraylist {
    static void reverseArrayList(ArrayList<Integer> al){
        int i=0;
        int j=al.size()-1;
        while(i<j){
            int temp=al.get(i);
            al.set(i, al.get(j));
            al.set(j,temp);
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> al= new ArrayList<Integer>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println(al);
        reverseArrayList(al);
        System.out.println(al);
        Collections.sort(al);
        System.out.println("ascending order"+al);
        Collections.sort(al,Collections.reverseOrder());
        System.out.println("descending order"+al);
    }
}
