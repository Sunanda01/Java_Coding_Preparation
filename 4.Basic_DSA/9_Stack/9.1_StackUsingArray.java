class MyStack{
    int arr[];
    int cap;
    int top=-1;
    MyStack(int c){
        cap=c;
        arr=new int[cap];
    }
    void push(int ele){
        if(top==cap-1){
            System.out.println("Stack is full");
            return;
        }
        top++;
        arr[top]=ele;
    }
    int peek(){
        if(top==-1){
            System.out.println("Stack is empty");
            return 0;
        }
       return arr[top]; 
    }
    boolean isEmpty(){
        return (top==-1);
    }
    int size(){
        return top+1;
    }
    int pop(){
        if(top==-1){
            System.out.println("Stack is empty");
            return 0;
        }
        int res=arr[top];
        top--;
        return res;
    }
    void printStack(){
        System.out.print("Stack => ");
        for(int i=0;i<=top;i++)
            System.out.print(arr[i]+" ");
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        MyStack s=new MyStack(2);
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

// Space Complexity: O(n) where n is the capacity of the stack.