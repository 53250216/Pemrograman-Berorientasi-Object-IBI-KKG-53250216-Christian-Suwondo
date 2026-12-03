package komposisi;

import java.util.*;

/**
 * Nama: ChristianSuwondo
 */
public class mainLibrary {
    public static void main(String[] args) {
        // Create beberapa object dari class book
        book b1 = new book("Bahasa Inggris 1", "Zidane Zulfan Zhari");
        book b2 = new book("Bahasa Inggris 2", "Yulia Khairunnisa");
        book b3 = new book("Matematika Ekonomi", "Christopher Hosea Wijaya");

        // Menciptakan daftar yang mengandung objek dari class book
        List<book> books = new ArrayList<book>();
        books.add(b1);
        books.add(b2);
        books.add(b3);

        library perpus = new library(books);
        List<book> bks = perpus.getTotalBooksInLibrary();
        for (book bk : bks) {
            System.out.println("Judul : " + bk.title + " dan " + "Pengarang : " + bk.author);
        }
    }
}