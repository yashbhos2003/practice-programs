package collection;
import java.util.ArrayList;
//import java.util.LinkedList;
import java.util.Iterator;
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Object> al=new ArrayList<Object>(5);//initialcapacity is option
       // LinkedList<Object> ll=new LinkedList<Object>();//all methods of arraylist ==linkedlist
        al.add(1);
        al.add("yash");
        al.add('a');
        al.add("yash");
        System.out.println(al);
        //initially 10 size arraylist was created and increased by (3n/2)+1 where n=10
        al.add(1,2);
        ArrayList<Object> newal=new ArrayList<Object>(5);//initialcapacity is option

        al.add(40);
        al.add(50);

        al.addAll(newal);
        System.out.println(al);

    //     System.out.println(al.get(0));
    //     al.remove(2);
    //     al.remove(Integer.valueOf(a))//removing an element e 
    //    // al.clear();//print empty list
    //    al.set(2,100);//modifying element at index i
    //    al.contains(100);
    //    //list.size()
       for(int i=0;i<al.size();i++){  //by get method
        System.out.println(al.get(i));
       }


        for(Object o:al){           //for each loop
            System.out.println(o);
        }

        Iterator<Object> it=al.iterator();//iterator

        while(it.hasNext()){
            System.out.println(it.next());
        }
       }
    }

