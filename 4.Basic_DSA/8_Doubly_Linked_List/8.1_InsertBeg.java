class Node{
    Node prev;
    int data;
    Node next;
    public Node(int x){
        prev=null;
        data=x;
        next=null;
    }
}

class DLL{
    public static Node insertbeg(Node head, int x){
        Node temp=new Node(x);
        temp.next=head;
        if(head!=null)
            head.prev=temp;
        return temp;
    }
    public static void printList(Node head){
        if(head==null) return;
        Node curr=head;
        do{
            System.out.print(curr.data+" ");
            curr=curr.next;
        }while(curr!=null);
        
    }
}

class Main {
    public static void main(String[] args) {
        Node head=null;
        head=DLL.insertbeg(head,10);
        head=DLL.insertbeg(head,20);
        head=DLL.insertbeg(head,30);
        head=DLL.insertbeg(head,40);
        head=DLL.insertbeg(head,50);
        DLL.printList(head);
    }
}

// Time Complexity: O(1), Space Complexity: O(1)