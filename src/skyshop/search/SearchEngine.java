package skyshop.search;


import skyshop.searchable.Searchable;
import java.util.LinkedList;
import java.util.List;

public class SearchEngine {
    private final List <Searchable> searchables;

    public SearchEngine(){
        searchables = new LinkedList<>();

    }

    public void add(Searchable name){
        searchables.add(name);
    }

    private List <Searchable> search(String search){
        List <Searchable> result = new LinkedList<>();
        for (Searchable item : searchables) {
            if (item != null && item.searchTerm().contains(search)){
                    result.add(item);
            }
        }
        return result;
    }

    public void printSearchResult(String name){
        List <Searchable> results = search(name);
        for(Searchable item : results){
            if (item != null){
                System.out.println(item.searchTerm());
            }
        }
    }

    public Searchable searchForTheMostSuitableElement(String search) throws BestResultNotFound{
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound(search);
        }
        Searchable best = null;
        int maxCount = 0;
        for (Searchable s : searchables) {
            if (s == null) continue;
            String term = s.searchTerm();
            if (term == null) continue;
            int count = 0;
            int index = 0;
            int indexString=term.indexOf(search,index);
            while (indexString!=-1){
                count++;
                index=indexString+search.length();
                indexString=term.indexOf(search,index);
            }
            if (count > maxCount) {
                maxCount = count;
                best=s;
            }
        }
        if (maxCount==0) {
            throw new BestResultNotFound(search);
        }
        return best;
    }
}
