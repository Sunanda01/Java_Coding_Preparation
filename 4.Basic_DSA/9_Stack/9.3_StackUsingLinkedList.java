import java.util.ArrayList;
class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
class MyStack{
    Node head;
    int size;
    MyStack(){
        head=null;
        size=0;
    }
    void push(int ele){
        Node temp=new Node(ele);
        temp.next=head;
        head=temp;
        size++;
    }
    int peek(){
        if(head==null)
            return -1;
        return head.data;
    }
    boolean isEmpty(){
        return (head==null);
    }
    int size(){
        return size;
    }
    int pop(){
        if(head==null)
            return -1;
        int res=head.data;
        head=head.next;
        size--;
        return res;
    }
    void printStack(){
        System.out.print("Stack => ");
        if(head==null){
            System.out.println("Stack is Empty");
            return;
        }
        Node curr=head;
        while(curr!=null){
            System.out.print(curr.data+" ");
            curr=curr.next;
        }
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        MyStack s=new MyStack();
        s.push(10);
        s.push(20);
        s.printStack();
        s.push(30);
        s.printStack();
        System.out.println("IsEmpty: "+s.isEmpty());
        System.out.println("Peek Element: "+s.peek());
        System.out.println("Size: "+s.size());
        System.out.println("Popped Element: "+s.pop());
        s.printStack();
        System.out.println("Size: "+s.size());
    }
}

// Time Complexity: O(1) for push(), pop(), peek(), isEmpty() and size() operations. O(n) for printStack() operation
// Space Complexity: O(n) 