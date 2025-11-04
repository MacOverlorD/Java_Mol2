package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class Heapsort {
    public int[] heapsort (int[] array){
        int n = array.length;
        //heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i);
        }
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }  
        //sort
        for (int i = n - 1; i > 0; i--) {
            int temp = array[0];
            array[0] = array[i];
            array[i] = temp;
            heapify(array, i, 0);
        }
        return array;
    }
    private void heapify(int[] array, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < n && array[left] < array[largest]) {
            largest = left; //left
        }
        if (right < n && array[right] < array[largest]) {
            largest = right; //right
        }
        if (largest != i) {
            int temp = array[i];
            array[i] = array[largest];
            array[largest] = temp; //swap
            heapify(array, n, largest);
        }
    }
}