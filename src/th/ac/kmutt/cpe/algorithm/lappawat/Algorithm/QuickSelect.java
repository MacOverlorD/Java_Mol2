package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class QuickSelect {
    public int select(int[] arr, int k) {
         if (k < 1 || k > arr.length) {
             throw new IllegalArgumentException("k is out of range");
         }
         // k is 1-based (1st smallest, 2nd smallest, ...)
         return quickSelect(arr, 0, arr.length - 1, k);
     }
     
    // Quickselect following the provided pseudocode (k is 1-based)
    private int quickSelect(int[] a, int l, int r, int k) {
        if (l == r) {
            return a[l];
        }
        int s = lomutoPartition(a, l, r);
        int targetIndex = l + k - 1; // the index of the kth smallest in [l..r]
        if (s == targetIndex) {
            return a[s];
        } else if (s > targetIndex) {
            return quickSelect(a, l, s - 1, k);
        } else {
            // elements in left part are (s - l + 1) smallest; need to find the
            // (k - (s - l + 1))th smallest in right subarray, which equals
            // (l + k - 1 - s) in the pseudocode
            int newK = l + k - 1 - s;
            return quickSelect(a, s + 1, r, newK);
        }
    }

    // LomutoPartition(A[l...r]) with pivot = A[l]
    private int lomutoPartition(int[] a, int l, int r) {
        int p = a[l];
        int s = l;
        for (int i = l + 1; i <= r; i++) {
            if (a[i] < p) {
                s = s + 1;
                swap(a, s, i);
            }
        }
        swap(a, l, s);
        return s;
    }

    private void swap(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}
