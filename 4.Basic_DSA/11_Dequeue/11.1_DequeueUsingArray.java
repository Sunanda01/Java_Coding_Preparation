class Deque {
    int cap, size, front;
    int arr[];

    Deque(int c) {
        cap = c;
        arr = new int[cap];
        size = 0;
        front = 0;
    }

    boolean isFull() {
        return (cap == size);
    }

    boolean isEmpty() {
        return (size == 0);
    }

    void insertFront(int x) {
        if (isFull())
            return;
        front = (front + cap - 1) % cap;
        arr[front] = x;
        size++;
    }

    void insertRear(int x) {
        if (isFull())
            return;
        int new_rear = (front + size) % cap;
        arr[new_rear] = x;
        size++;
    }

    void deleteFront() {
        if (isEmpty())
            return;
        front = (front + 1) % cap;
        size--;
    }

    void deleteRear() {
        if (isEmpty())
            return;
        size--;
    }

    int getFront() {
        if (isEmpty())
            return -1;
        else
            return arr[front];
    }

    int getRear() {
        if (isEmpty())
            return -1;
        else
            return arr[(front + size - 1) % cap];
    }

    int size() {
        return size;
    }

    void printList() {
        if (isEmpty())
            return;
        for (int i = 0; i < size; i++)
            System.out.print(arr[(front + i) % cap] + " ");
        System.out.println();
    }
}

class Main {
    public static void main(String[] args) {
        Deque dq = new Deque(5);

        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertFront(5);
        dq.insertFront(1);
        dq.printList(); 

        System.out.println("Front: " + dq.getFront()); 
        System.out.println("Rear: " + dq.getRear());   

        dq.deleteFront();
        dq.deleteRear();
        dq.printList(); 

        System.out.println("Size: " + dq.size());
    }
}

// Time Complexity: O(1) for all operations (insertFront, insertRear, deleteFront, deleteRear, getFront, getRear, size).
// Space Complexity: O(n) for storing n elements in the deque.