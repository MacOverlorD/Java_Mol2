package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.MakeaWish;

public class MakeaWish_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int[] order = new int[n];
        for(int i = 0; i < n ; i++){
            order[i] = sc.nextInt();
        }
        MakeaWish mw = new MakeaWish();
        int result = mw.solve(order);
        System.out.println(result);
        sc.close();
    }
}
