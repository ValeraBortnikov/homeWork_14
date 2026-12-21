package org.skypro.skyshop.search;

import java.util.Comparator;

public class SearchComparator implements Comparator<Searchable> {

    public int compare(Searchable o1, Searchable o2) {

        int lengthCompare = Integer.compare(o2.searchTerm().length(), o1.searchTerm().length());

        if (lengthCompare == 0) {
            return o1.searchTerm().compareTo(o2.searchTerm());
        }

        return lengthCompare;

    }

}
