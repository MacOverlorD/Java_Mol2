package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class Lottery {
    public int[] checkLottery(String lotteryNumber, String checkNumber) {
        int[] result = new int[2]; // result[0]=shifts, result[1]=index
        if (lotteryNumber == null || checkNumber == null) {
            result[0] = 0; result[1] = -1; return result;
        }
        int n = lotteryNumber.length();
        int m = checkNumber.length();
        if (m == 0) { result[0] = 0; result[1] = 0; return result; }
        if (m > n) { result[0] = 0; result[1] = -1; return result; }

        int[] table = buildShiftTable(checkNumber);

        int i = m - 1;
        int shifts = 0;
        while (i <= n - 1) {
            int k = 0;
            while (k <= m - 1 && checkNumber.charAt(m - 1 - k) == lotteryNumber.charAt(i - k)) {
                k++;
            }
            if (k == m) {
                result[0] = shifts; // number of shifts performed before finding
                result[1] = i - m + 1;
                return result;
            } else {
                char c = lotteryNumber.charAt(i);
                int shift = table[c];
                i = i + shift;
                shifts++;
            }
        }
        result[0] = shifts;
        result[1] = -1;
        return result;
    }
    // Build shift table for Horspool algorithm. Use extended ASCII table (size 256)
    private int[] buildShiftTable(String pattern) {
        int m = pattern.length();
        int[] table = new int[256];
        for (int i = 0; i < table.length; i++) {
            table[i] = m;
        }
        for (int j = 0; j <= m - 2; j++) {
            table[pattern.charAt(j)] = m - 1 - j;
        }
        return table;
    }
}