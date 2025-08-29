package Queue;

public class linkedlistQueue {
    static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }
    public static class queue{
        node head=null;
        node tail=null;
        int size=0;
        void add(int val){          
         node temp=new node(val);

         if(size==0){
            head=tail=temp;
          } else{
            tail.next=temp;
            tail=temp;
          } 
          size++;
        }

        void dispaly(){
            node a=head;
            while(a!=null){
                System.out.print(a.data+" ");
                a=a.next;
            }
            System.out.println();
        }

        int remove(){
            if(head==null){
                System.out.println("queue is empty");
                return -1;
            }
            node x=head;
            head=head.next;
            return x.data;
        }

        int peek(){
            if(head==null){
                System.out.println("queue is empty!");
                return -1;
            }
            return head.data;
        }
     } 
    public static void main(String[] args) {
        queue q=new queue();
        q.add(10);
        q.add(20);
        q.dispaly();
        System.out.println(q.remove());
        q.dispaly();   
        System.out.println(q.peek());
    }
}
