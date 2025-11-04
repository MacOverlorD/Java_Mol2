package th.ac.kmutt.cpe.algorithm.lappawat.Search;

import java.util.ArrayList;

public interface SearchStrategy<T extends Comparable<T>>{
    public int search(ArrayList<ArrayList<String>> list, int weight,int zone);
}
