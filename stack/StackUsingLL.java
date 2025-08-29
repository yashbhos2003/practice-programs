package stack;

public class StackUsingLL {
    static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }
    static class stack{
        node head=null;        
        int size=0;
        void push(int val){
            node temp=new node(val);
            temp.next=head;
            head=temp;
            size++;
        }

        int peek(){
            if(head==null){
                System.out.println("stack is empty");
                return -1;
            }
            return head.data;
        }

        int pop(){
            if(head==null){
                System.out.println("stack is empty");
                return -1;
            }
            int x=head.data;
            head=head.next;
            size--;
            return x;
        }

        void displayrecc(node h){
            if(h==null) return;
            displayrecc(h.next);
            System.out.print(h.data+" ");
        }

        void display(){
            displayrecc(head);
            System.out.println();
        }

        void displayrev(){        //this function can return a reverse linked list
            node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }
    } 
    public static void main(String[] args) {
        stack st=new stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.display();
        System.out.println(st.peek());
        System.out.println(st.pop());
        st.display();
    }
}
