class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
class MyQueue{
    int size;
    Node front, rear;
    MyQueue(){
        front=rear=null;
        size=0;
    }
    boolean isEmpty(){
        return(front==null);
    }
    int getRear(){
        if(rear==null)
            return -1;
        return rear.data;
    }
    int getFront(){
        if(front==null)
            return -1;
        return front.data;
    }
    void enqueue(int x){
        Node temp=new Node(x);
        if(front==null){
            front=rear=temp;
            return;
        }
        rear.next=temp;
        rear=temp;
        size++;
    }
    void dequeue(){
        if(front==null)
            return;
        front=front.next;
        size--;
    }
    int size(){
        return size;
    }
    void printList(){
        if(front==null)
            return;
        Node curr=front;
        System.out.print("Queue => ");
        while(curr!=null){
            System.out.print(curr.data+" ");
            curr=curr.next;
        }
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        MyQueue s=new MyQueue();
        s.enqueue(10);
        s.enqueue(20);
        s.printList();
        s.enqueue(30);
        s.printList();
        System.out.println("IsEmpty: "+s.isEmpty());
        System.out.println("Front: "+s.getFront()+" Rear: "+s.getRear());
        System.out.println("Size: "+s.size());
        s.dequeue();
        System.out.println("Front: "+s.getFront()+" Rear: "+s.getRear());
        s.printList();
        System.out.println("Size: "+s.size());
        s.enqueue(50);
        s.printList();
        System.out.println("Front: "+s.getFront()+" Rear: "+s.getRear());
    }
}

// Time Complexity: O(1) for all operations (enqueue, dequeue, getFront, getRear, isEmpty, size), except printList() which is O(n)  
// Space Complexity: O(n) for storing n elements in the queue