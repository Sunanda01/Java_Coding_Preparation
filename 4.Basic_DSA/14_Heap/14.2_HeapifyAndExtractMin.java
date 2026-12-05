class MinHeap{
    int []arr;
    int cap,size;
    MinHeap(int x){
        cap=x;
        size=0;
        arr=new int[x];
    }
    int left(int i){ 
        return (2*i+1);
    }
    int right(int i){ 
        return (2*i+2);
    }
    int parent(int i){
        return (i-1)/2;
    }

    void minHeapify(int i){
        int lt=left(i);
        int rt=right(i);
        int smallest=i;
        if(lt<size && arr[lt]<arr[i])
            smallest=lt;
        if(rt<size && arr[rt]<arr[smallest])
            smallest=rt;
        if(smallest!=i){
            int temp=arr[smallest];
            arr[smallest]=arr[i];
            arr[i]=temp;
            minHeapify(smallest);
        }
    }

    void buildHeap(){
        for(int i = (size/2 - 1); i >= 0; i--){
            minHeapify(i);
        }
    }
    
    void printHeap(){
        for(int i=0;i<size;i++)
            System.out.print(arr[i]+" ");
    }

    int extractMin(){
        if(size==0) return Integer.MAX_VALUE;
        if(size==1){
            size--;
            return arr[0];
        }
        int temp=arr[0];
        arr[0]=arr[size-1];
        arr[size-1]=temp;
        size--;
        minHeapify(0);
        return arr[size];
    }     
}

class Main {
    public static void main(String[] args) {
        MinHeap mh1=new MinHeap(10);
        mh1.arr = new int[]{10, 8, 9, 3, 2, 6, 5};
        mh1.size = 7;
        mh1.buildHeap();
        mh1.printHeap();
        System.out.println("\nMinHeap => "+mh1.extractMin());
        mh1.printHeap();        
    }
}

// Time Complexity => O(n), Space Complexity => O(1)