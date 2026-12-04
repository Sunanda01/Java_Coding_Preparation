import java.util.ArrayList;
class MyStack{
    ArrayList<Integer> al=new ArrayList<>();
    void push(int ele){
        al.add(ele);
    }
    int peek(){
        if(al.isEmpty()){
            System.out.println("Stack is Empty");
            return -1;
        }
        return al.get(al.size()-1);
    }
    boolean isEmpty(){
        return al.isEmpty();
    }
    int size(){
        return al.size();
    }
    int pop(){
        if(al.isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        int res=al.get(al.size()-1);
        al.remove(al.size()-1);
        return res;
    }
    void printStack(){
        System.out.print("Stack => ");
        if(al.isEmpty()){
            System.out.println("Stack is Empty");
            return;
        }
        for(int ele: al)
            System.out.print(ele+" ");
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