package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class QuickSort {
    /**
     * HoarePartitioning(A[l...r])
     */
    private int HoarePartition(int[] A, int l, int r) {
        int p = A[l];
        int i = l;
        int j = r + 1;

        while (true) {
            // move i to the right until A[i] >= p
            i++;
            while (i <= r && A[i] < p) {
                i++;
            }

            // move j to the left until A[j] <= p
            j--;
            while (j >= l && A[j] > p) {
                j--;
            }

            if (i < j) {
                int tmp = A[i];
                A[i] = A[j];
                A[j] = tmp;
            } else {
                break;
            }
        }

        // place pivot in its final place
        int tmp = A[l];
        A[l] = A[j];
        A[j] = tmp;

        return j;
    }

    /**
     * Quicksort(A[l...r])
     */
    public void quicksort(int[] A, int l, int r) {
        if (l < r) {
            int s = HoarePartition(A, l, r);
            quicksort(A, l, s - 1);
            quicksort(A, s + 1, r);
        }
    }
}
