package th.ac.kmutt.cpe.algorithm.lappawat.Search;

import java.util.ArrayList;

public class SearchContext<T extends Comparable<T>> {
    private SearchStrategy<T> strategy;

    public SearchContext(SearchStrategy<T> strategy){
        this.strategy = strategy;
    }

    public void setStrategy(SearchStrategy<T> strategy){
        this.strategy = strategy;
    }

    public int executeSearch(ArrayList<ArrayList<String>> list, int weight,int zone){
        return strategy.search(list, weight,zone);
    }
}