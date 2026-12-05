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
        mh.decreasekey(5,1);
        mh.printHeap();   
    }
}

// Time Complexity => O(log n), Space Complexity => O(1)