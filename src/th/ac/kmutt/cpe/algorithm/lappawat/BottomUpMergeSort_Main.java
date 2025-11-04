package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.BottomUpMergeSort;

public class BottomUpMergeSort_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int num = sc.nextInt();
        int[] order = new int[num];
        for(int i = 0; i < num; i++){
            order[i] = sc.nextInt();
        }
        // System.out.print(Arrays.toString(order));

        BottomUpMergeSort bb = new BottomUpMergeSort();
        int [] result = bb.bubblesort(order, num);
            System.out.println("Sorted: " + Arrays.toString(result));
        sc.close();
    }
}
