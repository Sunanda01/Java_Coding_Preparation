import java.util.*;

class Interval {
    int st, end;
    Interval(int st, int end) {
        this.st = st;
        this.end = end;
    }
}

class Solution {
    public static void mergeIntervals(Interval arr[], int n) {
    // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].st > arr[j + 1].st) {
                    Interval temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        int res = 0;
        for (int i = 1; i < n; i++) {
            if (arr[res].end >= arr[i].st) {
                arr[res].end = Math.max(arr[res].end, arr[i].end);
                arr[res].st = Math.min(arr[res].st, arr[i].st);
            } else {
                res++;
                arr[res] = arr[i];
            }
        }
    
        for (int i = 0; i <= res; i++) {
            System.out.println(arr[i].st + " " + arr[i].end);
        }
    }
}

class Main {
    public static void main(String[] args) {
        Interval arr[] = {
            new Interval(1, 3),
            new Interval(2, 6),
            new Interval(8, 10),
            new Interval(15, 18)
        };
        Solution.mergeIntervals(arr, arr.length);
    }
}

// Time Complexity: O(n^2), Space Complexity: O(1)