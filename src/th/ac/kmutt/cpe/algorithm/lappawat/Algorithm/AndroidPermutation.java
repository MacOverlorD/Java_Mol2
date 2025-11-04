package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;
import java.util.Arrays;
public class AndroidPermutation {
    public int[] getRanks(int n, String[] queries) {     // Next permutation 
        int m = queries.length;
        int[] res = new int[m];
        for (int qi = 0; qi < m; qi++) {
            String target = queries[qi];
            if (target.length() != n) {
                res[qi] = 0;
                continue;
            }
            char[] perm = target.toCharArray(); // start from the lexicographically first permutation of the characters
            Arrays.sort(perm);
            char[] goal = target.toCharArray();

            int count = 1; // the sorted permutation is rank 1
            if (Arrays.equals(perm, goal)) {
                res[qi] = count;
                continue;
            }
            boolean found = false; // generate next permutations following the pseudocode until we find the goal
            while (nextPermutation(perm)) {
                count++;
                if (Arrays.equals(perm, goal)) {
                    res[qi] = count;
                    found = true;
                    break;
                }
            }
            if (!found) res[qi] = 0; // not found (shouldn't happen for valid input)
        }
        return res;
    }
    private boolean nextPermutation(char[] a) {
        int n = a.length;
        int i = n - 2;
        while (i >= 0 && a[i] >= a[i + 1]) i--;
        if (i < 0) return false;
        int j = n - 1;
        while (a[j] <= a[i]) j--;
        // swap i and j
        char tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
        // reverse from i+1 to end
        int l = i + 1, r = n - 1;
        while (l < r) {
            tmp = a[l];
            a[l] = a[r];
            a[r] = tmp;
            l++; r--;
        }
        return true;
    }
}
