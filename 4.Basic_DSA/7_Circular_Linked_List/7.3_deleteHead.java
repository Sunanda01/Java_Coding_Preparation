class Node{
    int data;
    Node next;
    public Node(int x){
        data=x;
        next=null;
    }
}

class CLL{
    public static Node insertEnd(Node head, int x){
        Node temp=new Node(x);
        if(head==null){
            temp.next=temp;
            return temp;
        }
        temp.next=head.next;
        head.next=temp;
        int d=temp.data;
        temp.data=head.data;
        head.data=d;
        return temp;
    }
    public static void printList(Node head){
        if(head==null) return;
        Node curr=head;
        do{
            System.out.print(curr.data+" ");
            curr=curr.next;
        }while(curr!=head);
        
    }
    public static Node deleteHead(Node head){
        if(head==null) return null;
        if(head.next==head) return null;
        head.data=head.next.data;
        head.next=head.next.next;
        return head;
    }
}

class Main {
    public static void main(String[] args) {
        Node head=null;
        head=CLL.insertEnd(head,10);
        head=CLL.insertEnd(head,20);
        head=CLL.insertEnd(head,30);
        head=CLL.deleteHead(head);
        CLL.printList(head);
    }
}