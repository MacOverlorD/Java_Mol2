package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.ClosestPair2D;

public class ClosestPair2D_Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] points = new int[n][2];
        for (int i = 0; i < n; i++) {
            points[i][0] = sc.nextInt();
            points[i][1] = sc.nextInt();
        }
    ClosestPair2D closestPair = new ClosestPair2D();
    double minDist = closestPair.findClosestDistance(points);
    System.out.printf("%.3f\n", minDist);
        sc.close();
    }
}
