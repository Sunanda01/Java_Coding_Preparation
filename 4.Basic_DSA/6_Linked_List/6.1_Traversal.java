class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}

class LinkedList{
    public static void printList(Node node){
        Node curr=node;
        while(node!=null){
            System.out.println(curr.data+" ");
            curr=curr.next;
        }
    }
}

class Main {
    public static void main(String[] args) {
        Node head=new Node(10);
        Node n1=new Node(20);
        Node n2=new Node(40);
        Node n3=new Node(30);
        head.next=n1;
        head.next.next=n2;
        head.next.next.next=n3;
        LinkedList.printList(head);
    }
}

// Time Complexity: O(n), Space Complexity: O(1)