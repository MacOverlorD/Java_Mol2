package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.QuickSort;

public class QuickSort_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int[] order = new int[num];
        for (int i = 0; i < num; i++) {
            order[i] = sc.nextInt();
        }
        QuickSort qs = new QuickSort();
        qs.quicksort(order, 0, num - 1);

        for (int i = 0; i < num; i++) {
            System.out.print(order[i] + " ");
        }
        sc.close();
    }
}
