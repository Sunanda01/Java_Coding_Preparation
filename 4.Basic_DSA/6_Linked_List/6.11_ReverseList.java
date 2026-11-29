class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
class LinkedList{
    public static Node insertEnd(Node head, int num){
        Node newNode=new Node(num);
        Node curr=head;
        if(head==null)
            return newNode;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.next=newNode;
        return head;
    }    
    public static Node reverseList(Node head){
        if(head==null)
            return null;
        Node curr=head, prev=null;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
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
        head=LinkedList.insertEnd(head,10);
        head=LinkedList.insertEnd(head,20);
        head=LinkedList.insertEnd(head,25);
        head=LinkedList.insertEnd(head,30);
        head=LinkedList.insertEnd(head,35);
        LinkedList.printList(head);
        System.out.println();
        Node head1=LinkedList.reverseList(head);
        LinkedList.printList(head1);
    }
}

// Time Complexity: O(n), Space Complexity: O(1)