package Linkedlist;

public class Middle {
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

    static node middleNode(node head){
        node fast=head;
        node slow=head;

        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    
    public static void main(String[] args) {
        node a=new node(10);
        node b=new node(20);
        node c=new node(30);
        node d=new node(40);
        node e=new node(50);
        
        
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
       
        display(a);
        node mid=middleNode(a);
        System.out.println(mid.data);
    }
}
