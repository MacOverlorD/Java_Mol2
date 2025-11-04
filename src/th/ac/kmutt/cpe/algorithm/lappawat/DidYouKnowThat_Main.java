package th.ac.kmutt.cpe.algorithm.lappawat;

import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.DidYouKnowThat;

public class DidYouKnowThat_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int[] order = new int[num] ; 
        for(int i = 0; i < num ; i++){
            order[i] =  sc.nextInt();
        }
        // for(int i = 0; i < num ; i++){
        //     System.out.print(order[i] + " ");
        // }

        DidYouKnowThat dyk = new DidYouKnowThat();
        int[] result = dyk.Nextpermutation(order);
        for(int i = 0; i < num ; i++){
            System.out.print(result[i] + " ");
        }
        sc.close();
    }
}
