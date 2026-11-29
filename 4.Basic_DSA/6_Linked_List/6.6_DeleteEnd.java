class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
class LinkedList{
    public static Node insertBegin(Node node, int num){
        Node curr=new Node(num);
        curr.next=node;
        return curr;
    }   
    
    public static Node deleteEnd(Node head){
        if(head==null) return null;
        if(head.next==null) return null;
        Node curr=head;
        while(curr.next.next!=null){
            curr=curr.next;
        }
        curr.next=null;
        return head;
    }
    
    public static void printList(Node node){
        if(node==null){
            System.out.println("NULL");
            return;
        }
        Node curr=node;
        while(curr!=null){
            System.out.print(curr.data+" ");
            curr=curr.next;
        }
    }
}
class Main {
    public static void main(String[] args) {
        Node head=null;
        head=LinkedList.insertBegin(head,30);
        head=LinkedList.insertBegin(head,40);
        head=LinkedList.insertBegin(head,20);
        head=LinkedList.insertBegin(head,10);
        head=LinkedList.insertBegin(head,5);
        LinkedList.printList(head);
        System.out.println();
        Node head1=LinkedList.deleteEnd(head);
        LinkedList.printList(head1);
    }
}

// Time Complexity: O(n), Space Complexity: O(1)