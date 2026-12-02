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
    public static Node insertEnd(Node head, int x){
        Node temp=new Node(x);
        if(head==null)
            return temp;
        Node curr=head;
        while(curr.next!=null)
            curr=curr.next;
        curr.next=temp;
        temp.prev=curr;
        return head;
    }
    public static void printList(Node head){
        if(head==null) return;
        Node curr=head;
        do{
            System.out.print(curr.data+" ");
            curr=curr.next;
        }while(curr!=null);
        
    }
    public static Node reverseList(Node head){
        if(head==null || head.next==null) return head;
        Node prev=null, curr=head;
        while(curr!=null){
            prev=curr.prev;
            curr.prev=curr.next;
            curr.next=prev;
            curr=curr.prev;
        }
        return prev.prev;
    }
}

class Main {
    public static void main(String[] args) {
        Node head=null;
        head=DLL.insertEnd(head,10);
        head=DLL.insertEnd(head,20);
        head=DLL.insertEnd(head,30);
        head=DLL.insertEnd(head,40);
        head=DLL.insertEnd(head,50);
        DLL.printList(head);
        System.out.println();
        head=DLL.reverseList(head);
        DLL.printList(head);
    }
}

// Time Complexity: O(n), space Complexity: O(1)