package stack;

public class Stackusingarray {
    static class stack{
        int[] arr=new int[5];
        int idx=0;
        
        void push(int val){
            if(isFull()){
                System.out.println("stack is full");
                return ;
            }
            arr[idx]=val;
            idx++;
        }

        int peek(){
            if(idx==0){
                System.out.println("stack is empty");
                return -1;
            }
            return arr[idx-1];
        }

        int pop(){
            if(idx==0){
                System.out.println("stack is empty");
                return -1;
            }
            int top=arr[idx-1];
            arr[idx-1]=0;
            idx--;
            return top; 
        }

        int size(){
            return idx;
        }

        boolean isEmpty(){
            if(idx==0){
                return true;
            }
            else{
                return false;
            }
        }

        boolean isFull(){
            if(idx==arr.length) return true;
            else return false;
        }

        int capacity(){
            return arr.length;
        }

        void display(){
            for(int i=0;i<idx;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        stack st =new stack();
        st.push(4);
        st.display();
        st.push(5);
        st.push(1); 
        st.display();
        System.out.println(st.peek());
        System.out.println(st.pop());
        st.display();
        System.out.println(st.size());
        System.out.println(st.isEmpty());
        System.out.println(st.isFull());
        System.out.println(st.capacity());
    }
}
