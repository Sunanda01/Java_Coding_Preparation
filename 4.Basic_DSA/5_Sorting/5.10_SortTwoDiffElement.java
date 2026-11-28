class Sort{
    public static void qsort(int arr[],int n){
        int i=-1, j=n;
        while(true){
            do{i++;} while(arr[i]<0);
            do{j--;} while(arr[j]>0);
            if(i>=j) return;
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    }
}

class Main {
    public static void main(String[] args) {
        int arr1[]={-8,6,2,-3,5};
        int len=arr1.length;
        Sort.qsort(arr1,len);
        System.out.println("After Sorting");
        for(int i=0;i<len;i++)
            System.out.print(arr1[i]+" ");
    }
}

// Time Complexity: O(n), Space Complexity: O(1)