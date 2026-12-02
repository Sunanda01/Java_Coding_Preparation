class Node{
    int data;
    Node next;
    public Node(int x){
        data=x;
        next=null;
    }
}

class CLL{
    public static Node insertBegin(Node head, int x){
        Node temp=new Node(x);
        if(head==null){
            temp.next=temp;
            return temp;
        }
        else{
            temp.next=head.next;
            head.next=temp;
            int t=temp.data;
            temp.data=head.data;
            head.data=t;
            return head;
        }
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
        head=CLL.insertBegin(head,10);
        head=CLL.insertBegin(head,20);
        head=CLL.insertBegin(head,30);
        CLL.printList(head);
    }
}

// Time Complexity: O(1), Space Complexity: O(1)