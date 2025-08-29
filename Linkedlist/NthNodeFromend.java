package Linkedlist;

public class NthNodeFromend {
    static class Node{
        int data;
        Node Next;
        Node(int data){
            this.data=data;
        }
    }
    static class linkedlist{
        static void display(Node head){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.Next;
            }
           System.out.println();
        }
        static Node nth(Node head,int n){
            Node slow=head;
            Node fast=head;
            for(int i=1;i<=n;i++){
                 fast=fast.Next;
            }
            while(fast!=null){
                fast=fast.Next;
                slow=slow.Next;
            }
            return slow;
        }
        static void deletefromnth(Node head,int n){
            Node fast=head;
            Node slow=head;

            for(int i=1;i<=n;i++){
                fast=fast.Next;
            }
            if(fast==null){
                head=head.Next;
                display(head);
                return;
            }
            while(fast.Next!=null){
                fast=fast.Next;
                slow=slow.Next;
            }
            slow.Next=slow.Next.Next;
            display(head);
        }
        static Node middle(Node head){//for even condition
            Node fast=head;
            Node slow=head;
            while(fast!=null){
                slow=slow.Next;
                fast=fast.Next.Next;
            }
            return slow;
        }
        static Node oddmiddle(Node head){//for even condition
            Node fast=head;
            Node slow=head;
            while(fast.Next!=null){
                slow=slow.Next;
                fast=fast.Next.Next;
            }
            return slow;
        }
    }

    public static void main(String[] args) {
        Node a=new Node(10);
        Node b=new Node(20);
        Node c=new Node(30);
        Node d=new Node(40);
        Node e=new Node(50);

        a.Next=b;
        b.Next=c;
        c.Next=d;
        d.Next=e;
        linkedlist.display(a);
        //Node q=linkedlist.nth(a,3);
       // System.out.println(q.data);
       //linkedlist.deletefromnth(a, 4);
       Node mid=linkedlist.oddmiddle(a);
       System.out.println(mid.data);
    }
}
