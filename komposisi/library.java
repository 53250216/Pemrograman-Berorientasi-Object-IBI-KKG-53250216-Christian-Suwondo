package komposisi;

import java.util.*;

/**
 * Nama: ChristianSuwondo
 */
public class library {
    private final List<book> books;

    public library(List<book> books) {
        this.books = books;
    }

    public List<book> getTotalBooksInLibrary() {
        return books;
    }
}