package th.ac.kmutt.cpe.algorithm.lappawat;

import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.Android;

public class Android_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        String[] passwords = new String[m];
        for (int i = 0; i < m; i++) {
            passwords[i] = sc.next();
        }

        Android android = new Android();
        for (int i = 0; i < m; i++) {
            long result = android.unlock(passwords[i],n);
            System.out.println(result);
        }

        sc.close();
    }
}
