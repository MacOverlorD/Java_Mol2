package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.Lottery;

public class Lottery_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Lottery lottery = new Lottery();
        // Read multiple test cases until EOF. Each test case: n m, text, pattern
        while (sc.hasNextInt()) {
            int firstsentencelength = sc.nextInt();
            if (!sc.hasNextInt()) break; // guard
            int secondsentencelength = sc.nextInt();
            if (!sc.hasNext()) break;
            String firstsentence = sc.next();
            if (!sc.hasNext()) break;
            String secondsentence = sc.next();
            
            int[] res = lottery.checkLottery(firstsentence, secondsentence);
            int shifts = res[0];
            int index = res[1];
            if (index >= 0) {
                System.out.println("YES " + shifts + " " + index);
            } else {
                System.out.println("NO " + shifts + " " + index);
            }
            break; // guard
        }
        sc.close();
    }
}
