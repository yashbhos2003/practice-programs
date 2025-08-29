package collection;

import java.util.TreeSet;

public class TreesetDemo {
    public static void main(String[] args) {
        int arr[]={1,4,2,6,3,5,8,9};
        
        TreeSet <Integer> t=new  TreeSet<Integer>();
        for(int i=0;i<arr.length;i++){
            t.add(arr[i]);
        }
        System.out.println(t);
    }
}
