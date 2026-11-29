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
    public static void printMiddle(Node head){
        if(head==null)
            return;
        Node slow=head, fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        System.out.println("\nMiddle is "+slow.data);
    }
    public static void printList(Node node){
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
        LinkedList.printMiddle(head);
    }
}

// Time Complexity: O(n), Space Complexity: O(1)