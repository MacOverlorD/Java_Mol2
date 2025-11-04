package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class PancakeSort {
    private void flip(int[]arr , int stop){
        int start = 0;
        while(start < stop){
            int temp = arr[start];
            arr[start] = arr[stop];
            arr[stop] = temp;
            start++;
            stop--;
        }
    }

    public int[] pancakeSort(int[] arr){
        int n = arr.length;
        for(int i = n; i > 1 ; i--){
            int maxIndex = 0;
            for(int j = 1 ; j < i ; j++){
                if(arr[j] > arr[maxIndex]){
                    maxIndex = j;
                }
            }
            if(maxIndex != i - 1){
                if(maxIndex != 0){
                    flip(arr , maxIndex);
                }
                flip(arr , i - 1);
            }
        }
        return arr;
    }


}
