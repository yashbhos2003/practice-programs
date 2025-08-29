package Linkedlist;
public class ReverseLinkedList {
     static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }
    static void display(node head){
        node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    static node reverseLinkedList(node head){
        node prev=null;
        node curr=head;
        while(curr!=null){
            node agla=curr.next;
            curr.next=prev;
            prev=curr;
            curr=agla;
        }
        return prev;
        //display(prev);
    }
    public static void main(String[] args) {
        node a=new node (10);
        node b=new node(20);
        node c=new node(30);
        node d=new node(40);

        a.next=b;
        b.next=c;
        c.next=d;

        display(a);
       
        node n=reverseLinkedList(a);
        display(n);
    }
}
