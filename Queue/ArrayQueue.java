package Queue;

public class ArrayQueue {
    public static class queue{
        int r=-1;
        int f=-1;
        int size=0;
        int arr[]=new int[5];
        public void add(int val){
            if(r==arr.length-1){
                System.out.println("queue is full!");
                return;
            }
            if(f==-1){
                f=0;
                r=0;
                arr[0]=val;
            }
            else{            
            arr[++r]=val;            
            size++;
            }
        }

        public int remove(){
            if(size==0){
                System.out.println("queue is empty!");
                return -1;
            }
            f++;
            size--;
            return arr[f-1];
            
        }

        public int peek(){
            if(size==0){
                System.out.println("queue is empty!");
                return -1;
            }
            return arr[f];
        }

        public void display(){
            if(size==0){
                System.out.println("queue is empty!");
                return;
            }
            for(int i=f;i<=r;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }

        public boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
    }
    public static void main(String[] args) {
        queue q=new queue();
         q.add(10);
         q.add(20);
         q.add(30);
        q.display();
        System.out.println(q.remove());
        q.display();
       System.out.println(q.peek()); 
       System.out.println(q.isEmpty());
    }
}
