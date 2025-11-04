package th.ac.kmutt.cpe.algorithm.lappawat;
import java.util.*;
import th.ac.kmutt.cpe.algorithm.lappawat.Algorithm.HashTable;

public class HashTable_Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Z = sc.nextInt();
        int numberofstrings = sc.nextInt();
        HashTable hashTable = new HashTable(Z);
        for (int i = 0; i < numberofstrings; i++) {
            if (!sc.hasNext()) break;
            String str = sc.next();
            hashTable.insert(str);
        }

        // Print table
        String[] table = hashTable.getTable();
        System.out.println(Arrays.toString(table));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < table.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(table[i] == null ? "NULL" : table[i]);
        }
        System.out.println(sb.toString());
        sc.close();
    }
}
