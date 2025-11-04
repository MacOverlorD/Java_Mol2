package th.ac.kmutt.cpe.algorithm.lappawat;

import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.AndroidPermutation;

public class AndroidPermutation_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    if (!sc.hasNextInt()) { sc.close(); return; }
    int n = sc.nextInt();
        int m = sc.nextInt();
        String[] queries = new String[m];
        for (int i = 0; i < m; i++) {
            queries[i] = sc.next();
        }

        AndroidPermutation perm = new AndroidPermutation();
        int[] ranks = perm.getRanks(n, queries);
        for (int r : ranks) {
            System.out.println(r);
        }
        sc.close();
    }
}
