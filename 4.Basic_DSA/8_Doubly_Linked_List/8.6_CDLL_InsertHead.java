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

class CDLL{
    public static Node insertHead(Node head, int x){
        Node temp=new Node(x);
        if(head==null){
             temp.next=temp;
             temp.prev=temp;
             return temp;   
        }
            
        temp.prev=head.prev;
        temp.next=head;
        head.prev.next=temp;
        head.prev=temp;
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
}

class Main {
    public static void main(String[] args) {
        Node head=null;
        head=CDLL.insertHead(head,10);
        head=CDLL.insertHead(head,20);
        head=CDLL.insertHead(head,30);
        head=CDLL.insertHead(head,40);
        head=CDLL.insertHead(head,50);
        CDLL.printList(head);
        System.out.println();
    }
}

// Time Complexity: O(1), Space Complexity: O(1)