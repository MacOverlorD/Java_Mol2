package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class BottomUpMergeSort {

    private void merge(int[] A, int left, int mid, int right) {
        if (left >= mid || mid >= right) return; // nothing to merge

        int[] temp = new int[right - left];
        int i = left, j = mid, k = 0;
        while (i < mid && j < right) {
            if (A[i] <= A[j]) {
                temp[k++] = A[i++];
            } else {
                temp[k++] = A[j++];
            }
        }
        while (i < mid) temp[k++] = A[i++];
        while (j < right) temp[k++] = A[j++];

        // copy merged data back to A
        System.arraycopy(temp, 0, A, left, temp.length);
    }

    /**
     * Bottom-up merge sort (keeps original signature). Implements the
     * pseudocode provided: iterative doubling of subarray size and merging
     * adjacent runs.
     *
     * @param order array to sort (modified in-place)
     * @param num length of valid elements in the array
     * @return the same array reference (sorted)
     */
    
    public int[] bubblesort(int[] order, int num) {
        if (order == null) return null;
        if (num < 2) return order;

        int i = 1;
        while (i < num) {
            int j = 0;
            while (j < num - i) {
                if (num < j + (2 * i)) {
                    // merge A[j ... j+i-1] with A[j+i ... num-1]
                    merge(order, j, j + i, num);
                } else {
                    // merge A[j ... j+i-1] with A[j+i ... j+2*i-1]
                    merge(order, j, j + i, j + 2 * i);
                }
                j = j + 2 * i;
            }
            i = i * 2;
        }
        return order;
    }
}
