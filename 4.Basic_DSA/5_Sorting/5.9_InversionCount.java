class Sort{
    public static int countInv(int arr[],int l, int h){
        int res=0;
        if(l<h){
            int m=l+(h-l)/2;
            res+=countInv(arr,l,m);
            res+=countInv(arr,m+1,h);
            res+=countandMerge(arr,l,m,h);
        }
        return res;
    }
    public static int countandMerge(int arr[],int l, int m, int h){
        int n1=m-l+1;
        int n2=h-m;
        int[] left=new int[n1];
        int[] right=new int[n2];
        for(int i=0;i<n1;i++)
            left[i]=arr[l+i];
        for(int i=0;i<n2;i++)
            right[i]=arr[m+1+i];
        int res=0, i=0, j=0, k=l;
        while(i<n1 && j<n2){
            if(left[i]<=right[j]){
                arr[k]=left[i];
                i++;
            }
            else{
                arr[k]=right[j];
                res+=n1-i;
                j++;
            }
            k++;
        }
        while(i<n1){
            arr[k]=left[i];
            i++;
            k++;
        }
        while(j<n2){
            arr[k]=right[j];
            j++;
            k++;
        }
        return res;
    }
}

class Main {
    public static void main(String[] args) {
        int arr1[]={2,5,8,11,3,6,9,13};
        int arr2[]={10,20,30,40};
        int arr3[]={40,30,20,10};
        int h=arr1.length;
        int res=Sort.countInv(arr1,0,h-1);
        System.out.println(res);
    }
}

// Time Complexity: O(nlogn), Space Complexity: O(n)        