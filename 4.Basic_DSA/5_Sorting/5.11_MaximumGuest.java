class Sort{
    public static int maxGuest(int arr1[], int arr2[], int n){
        bubbleSort(arr1,n);
        bubbleSort(arr2,n);
        int i=1, j=0, res=1, curr=1;
        while(i<n && j<n){
            if(arr1[i]<arr2[j]){
                curr++;
                i++;
            }
            else{
                curr--;
                j++;
            }
            res=Math.max(res,curr);
        }
        return res;
    }
    public static void bubbleSort(int arr[],int n){
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
}

class Main {
    public static void main(String[] args) {
        int arr1[]={800,700,600,500};
        int arr2[]={840,820,830,530};
        int len=arr1.length;
        int res=Sort.maxGuest(arr1,arr2,len);
        System.out.println("Maximum Guest is "+res);
    }
}

// Time Complexity: O(n^2), Space Complexity: O(1)