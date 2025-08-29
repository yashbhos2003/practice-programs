package collection;
import java.util.Stack;
public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<Integer>();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st);
        System.out.println(st.peek());
        st.pop();
        System.out.println(st);

    }
}
