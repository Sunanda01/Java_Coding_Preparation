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
    public static void removeDuplicates(Node head){
        Node curr=head;
        while(curr!=null && curr.next!=null){
            if(curr.data==curr.next.data)
                curr.next=curr.next.next;
            else
                curr=curr.next;
        }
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
        head=LinkedList.insertEnd(head,20);
        head=LinkedList.insertEnd(head,30);
        head=LinkedList.insertEnd(head,30);
        head=LinkedList.insertEnd(head,30);
        head=LinkedList.insertEnd(head,35);
        head=LinkedList.insertEnd(head,40);
        LinkedList.printList(head);
        System.out.println();
        LinkedList.removeDuplicates(head);
        LinkedList.printList(head);
    }
}

// Time Complexity: O(n), Space Complexity: O(1)