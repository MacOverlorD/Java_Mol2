package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.Heapsort;

public class HeapSort_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Heapsort hs = new Heapsort();
        int[] sortedArr = hs.heapsort(arr);
        for (int i = 0; i < n; i++) {
            System.out.print(sortedArr[i] + " ");
        }
        sc.close();
    }
}
