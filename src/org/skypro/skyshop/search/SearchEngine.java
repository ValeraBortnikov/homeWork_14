package org.skypro.skyshop.search;

public class SearchEngine {
    private final Searchable[] searchables;
    private int count = 0;

    public SearchEngine(int size) {
        this.searchables = new Searchable[size];
    }

    public void add(Searchable addSearchItem) {

        if (count < searchables.length) {
            searchables[count++] = addSearchItem;
        }
    }

    public Searchable[] search(String query) {
        Searchable[] result = new Searchable[5];
        int foundItem = 0;

        for (Searchable item : searchables) {

            if (item == null) {
                continue;
            }

            if (item.searchTerm().contains(query)) {
                result[foundItem++] = item;
                if (foundItem == 5) {
                    break;
                }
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
