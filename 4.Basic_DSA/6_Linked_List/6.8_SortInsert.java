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
    public static Node sortInsert(Node head, int ele){
        Node curr=head;
        Node temp=new Node(ele);
        if(head==null)
            return temp;
        if(ele<head.data){
            temp.next=head;
            return temp;
        }
        while(curr.next!=null && curr.next.data<ele)
            curr=curr.next;
        temp.next=curr.next;
        curr.next=temp;
        return head;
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
        LinkedList.printList(head);
        System.out.println();
        head=LinkedList.sortInsert(head,15);
        head=LinkedList.sortInsert(head,5);
        head=LinkedList.sortInsert(head,35);
        LinkedList.printList(head);
    }
}
