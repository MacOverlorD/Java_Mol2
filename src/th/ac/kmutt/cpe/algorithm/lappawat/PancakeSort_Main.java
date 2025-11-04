package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.PancakeSort;

public class PancakeSort_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int[] pancake = new int[num] ; 
        for(int i = 0; i < num ; i++){
            pancake[i] =  sc.nextInt();
        }

        PancakeSort ps = new PancakeSort();
        int[] Result = ps.pancakeSort(pancake);
        for(int i = 0; i < num ; i++){
            System.out.print(Result[i] + " ");
        }

        sc.close();
    }
}
