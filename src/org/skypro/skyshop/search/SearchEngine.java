package org.skypro.skyshop.search;

import java.util.LinkedList;
import java.util.List;

public class SearchEngine {
    private final List<Searchable> searchables = new LinkedList<>();

    // Данный метод тал неактуальным с связи с переходом на коллекции
    //public SearchEngine(int size) {
        //this.searchables = new Searchable[size];
    //}

    public void add(Searchable addSearchItem) {

        searchables.add(addSearchItem);
    }

    public List<Searchable> search(String query) {
        List<Searchable> result = new LinkedList<>();
        int foundItem = 0;

        for (Searchable item : searchables) {

            if (item == null) {
                continue;
            }

            if (item.searchTerm().contains(query)) {
                result.add(item);
            }
        }

        return result;
    }

    public Searchable BestResult(String query) throws BestResultNotFound {

        // Результат лучшего совпадения в поиске
        Searchable result = null;

        int qtyFound = 0;

        // Обработка данных в массиве
        for (Searchable searchable : searchables) {

            if (searchable != null) {
                String searchString = searchable.searchTerm().toLowerCase();

                int score = 0;
                int index = 0;

                while ((index = searchString.indexOf(query.toLowerCase(), index)) !=-1) {
                    score++;
                    index++;
                }

                if (score > qtyFound) {
                    qtyFound = score;
                    result = searchable;
                }
            }

        }

        // Ничего не нашли
        if (result == null) {
            throw new BestResultNotFound("Для поискового \"запроса\" " + query + " не найдено подходящих статей");
        }

        System.out.println(result.getStringRepresentation());

        return result;

    }
}
