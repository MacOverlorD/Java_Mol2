package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class DidYouKnowThat {
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start++, end--);
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public int[] Nextpermutation(int[] order){
        int n = order.length;
        int pivot = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (order[i] < order[i + 1]) {
                pivot = i;
                break;
            }
        }
        if (pivot == -1) {
            reverse(order, 0, n - 1);
            return order;
        }
        for (int i = n - 1; i > pivot; i--) {
            if (order[i] > order[pivot]) {
                swap(order, i, pivot);
                break;
            }
        }
        reverse(order, pivot + 1, n - 1);
        return order;
    }
}
