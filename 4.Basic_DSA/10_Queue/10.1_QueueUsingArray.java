class MyQueue{
    int cap, size, front;
    int arr[];
    MyQueue(int c){
        cap=c;
        arr=new int[cap];
        size=0;
        front=0;
    }
    boolean isFull(){
        return(cap==size);
    }
    boolean isEmpty(){
        return (size==0);
    }
    int getRear(){
        if(isEmpty())
            return -1;
        return (front+size-1)%cap;
    }
    int getFront(){
        if(isEmpty())
            return -1;
        return front;
    }
    void enqueue(int x){
        if(isFull()){
            System.out.println("FULL!!!");
            return;
        }
        int rear=getRear();
        rear=(rear+1)%cap;
        arr[rear]=x;
        size++;
    }
    void dequeue(){
        if(isEmpty())
            return;
        front=(front+1)%cap;
        size--;
    }
    int size(){
        return size;
    }
    void printList(){
        if(isEmpty())
            return;
        System.out.print("Queue => ");
        for(int i=0;i<size;i++)
            System.out.print(arr[i]+" ");
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        MyQueue s=new MyQueue(3);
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

// Time Complexity: O(1) for all operations, except printList() which is O(n)
// Space Complexity: O(n) for storing the elements in the queue