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

    void insert(int ele){
        if(size==cap) return;
        size++;
        arr[size-1]=ele;
        for(int i=size-1; i!=0 && arr[parent(i)]>arr[i];){
            int temp=arr[i];
            arr[i]=arr[parent(i)];
            arr[parent(i)]=temp;
            i=parent(i);
        }
    }

    void decreasekey(int i, int x){
        if(i < 0 || i >= size) return;
        arr[i]=x;
        while(i!=0 && arr[parent(i)]>arr[i]){
            int temp=arr[i];
            arr[i]=arr[parent(i)];
            arr[parent(i)]=temp;
            i=parent(i);
        }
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

    void deleteKey(int i){
        if(i<0 || i>=size) return;
        decreasekey(i,Integer.MIN_VALUE);
        extractMin();
        
    }
    
    void printHeap(){
        for(int i=0;i<size;i++)
            System.out.print(arr[i]+" ");
    }     
}

class Main {
    public static void main(String[] args) {
        MinHeap mh=new MinHeap(10);
        mh.insert(3);
        mh.insert(8);
        mh.insert(10);
        mh.insert(2);
        mh.insert(4);
        mh.insert(9);
        mh.insert(6);
        mh.printHeap();  
        System.out.println();
        mh.deleteKey(1);
        mh.printHeap();   
    }
}

// Time Complexity: O(logn) for deleteKey() and O(logn) for decreasekey() and O(logn) for extractMin() so overall O(logn)
// Space Complexity: O(1)