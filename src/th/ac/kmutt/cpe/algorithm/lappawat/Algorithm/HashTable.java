package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class HashTable {
    private String[] table;
    private int Z;

    public HashTable(int Z) {
        this.Z = Z;
        this.table = new String[Z];
        for (int i = 0; i < Z; i++) this.table[i] = null;
    }

    // Insert string using hash function described in assignment and linear probing
    public void insert(String str) {
        if (str == null) return;
        int sum = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                sum += (c - 'A' + 1);
            } else if (c >= 'a' && c <= 'z') {
                // accept lowercase too by mapping to uppercase order
                sum += (c - 'a' + 1);
            } else {
                // ignore other characters
            }
        }
        int idx = sum % Z;
        int start = idx;
        while (table[idx] != null) {
            idx = (idx + 1) % Z;
            if (idx == start) {
                // table full (shouldn't happen if Z >= n), just return
                return;
            }
        }
        table[idx] = str;
    }

    public String[] getTable() {
        return table;
    }
}
