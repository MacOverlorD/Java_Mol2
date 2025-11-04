package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.PresortUnique;

public class PresortUnique_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int[] order = new int[n];
        for (int i = 0; i < n ; i++){
            order[i] = sc.nextInt();
        }
        PresortUnique ps = new PresortUnique();
        int[] result = ps.removeduplicate(order, n);
        int num = result.length;
        for(int i = 0;i < num ;i++){
            System.out.print( result[i] + " ");
        }
        sc.close();
    }
}
