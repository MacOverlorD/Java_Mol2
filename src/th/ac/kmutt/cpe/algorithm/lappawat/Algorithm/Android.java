package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

import java.util.Arrays;

public class Android {
    // Compute 1-based lexicographic rank of the permutation `password` among
    // all permutations of its characters.
    public long unlock(String password,int n) {

        // Precompute factorials up to n
        long[] fact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) fact[i] = fact[i - 1] * i;

        // Create sorted list of characters present
        char[] chars = password.toCharArray();
        char[] sorted = Arrays.copyOf(chars, n);
        Arrays.sort(sorted);

        boolean[] used = new boolean[n];

        long rank0 = 0; // 0-based rank

        for (int i = 0; i < n; i++) {
            char c = chars[i];

            // count unused characters smaller than c
            int smaller = 0;
            int pos = -1;
            for (int j = 0; j < n; j++) {
                if (used[j]) continue;
                if (sorted[j] < c) smaller++;
                if (sorted[j] == c) { pos = j; break; }
            }

            rank0 += (long) smaller * fact[n - 1 - i];

            // mark current char as used
            if (pos >= 0) used[pos] = true;
            else {
                // should not happen for valid input where password has distinct chars
                throw new IllegalArgumentException("Invalid password characters");
            }
        }

        return rank0 + 1; // convert to 1-based
    }
}
