package th.ac.kmutt.cpe.algorithm.lappawat.Sorting;

import java.util.*;

public interface SortStrategy<T extends Comparable<T>>{
    public void sort(ArrayList<T> list);
}