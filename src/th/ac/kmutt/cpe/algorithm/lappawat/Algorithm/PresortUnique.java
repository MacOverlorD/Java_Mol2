package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class PresortUnique {

    private void swap (int arr[],int left, int right){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }

    public static int[] removeElement(int[] originalArray, int indexToRemove) {
        if (originalArray == null || indexToRemove < 0 || indexToRemove >= originalArray.length) {
            return originalArray;
        }

        int[] newArray = new int[originalArray.length - 1];
        for (int i = 0, j = 0; i < originalArray.length; i++) {
            if (i != indexToRemove) {
                newArray[j++] = originalArray[i];
            }
        }
        return newArray;
    }

    public int[] bubblesort (int arr[], int n){
        for(int i = 0; i < n-1; i++){
            boolean swapped = false;
            for(int j = 0; j< n-i-1 ; j++){
                if (arr[j] > arr[j+1]){
                    swap(arr, j, j+1);
                    swapped = true;
                }

            }
            if(swapped == false){
                break;
            }
        }
        return arr;
    }

    public int[] removeduplicate (int[] order, int n){
        bubblesort(order, n);
        for(int i = 0; i < n-1; i++){
            if(order[i] == order[i+1]){
                order = removeElement(order, i+1);
                n--;
                i--;
            }
        }
        return order;
    }
}
