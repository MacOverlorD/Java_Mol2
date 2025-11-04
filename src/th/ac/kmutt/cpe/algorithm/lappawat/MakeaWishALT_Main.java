package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.Scanner;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.MakeaWishALT;

public class MakeaWishALT_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        MakeaWishALT solve = new MakeaWishALT();
        int result = solve.MaxSum(arr, 0, n - 1);
        System.out.println(result);
        sc.close();
    }
}
