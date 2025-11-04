package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.QuickSelect;

public class QuickSelect_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] order = new int[n];
        for (int i = 0; i< n ;i++){
            order[i] = sc.nextInt();
        }
        int search = sc.nextInt();
        QuickSelect qs = new QuickSelect();
        int kth = qs.select(order, search);
        System.out.println(kth);
        sc.close();
    }
}
