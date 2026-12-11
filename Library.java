/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Timothy Reid
 * @email tpreid@mtu.edu
 * 
 * @date 12/11/2026
 */

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class Library {
    ArrayList<Book> listOfBooks;

    public Library() {
        listOfBooks = new ArrayList<Book>();
    }

    public Library(ArrayList<Book> listOfBooks) {
        this.listOfBooks = new ArrayList<Book>(listOfBooks);
    }

    // given the name of a file as an input parameter, will read and load all books
    // in the file into the list.
    public void loadBooks(String fileName) {
        try {
            String fileContent = Files.readString(Path.of(fileName));
            String[] contentLines = fileContent.split("\n");

            Integer numberOfBooks = Integer.valueOf(contentLines[0].trim());

            for (int i = 1; i < (numberOfBooks) * 4; i += 4) {

                listOfBooks.add(new Book(contentLines[i + 1].trim(), contentLines[i + 2].trim(),
                        Integer.valueOf(contentLines[i].trim()), contentLines[i + 3].trim().split(",")));
                System.out.println(i);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // returns a list of all books in the library. This should not be the list
    // stored in your instance variable. It should be a copy of that list.
    public ArrayList<Book> getAllBooks() {
        return new ArrayList<Book>(listOfBooks);
    }

    // given a Book as an input parameter, removes it from your books list.
    public void removeBook(Book book) {
        listOfBooks.remove(book);
    }

    // given an id as an input parameter, returns the book that has that id.
    public Book getBookById(int id) {

        for (Book book : listOfBooks) {
            if (book.getId() == id) {
                return book;
            }
        }
        return new Book();
    }

    // returns a list of every keyword used in the library. It should not contain
    // duplicates.
    public ArrayList<String> getAllKeywords() {
        ArrayList<String> listOfKeywords = new ArrayList<>();
        for (Book book : listOfBooks) {
            for (String keyword : book.getKeywords()) {
                listOfKeywords.add(keyword);
            }
        }

        listOfKeywords.sort(null);

        for (int i = 1; i < listOfKeywords.size(); i++) {
            if (listOfKeywords.get(i - 1).equals(listOfKeywords.get(i))) {
                listOfKeywords.remove(i);
                i--;
            }
        }

        return listOfKeywords;
    }

    // accepts an author’s full name as an input parameter and returns a list of all
    // books that were written by that author. This search should not be case
    // sensitive.
    public ArrayList<Book> getAllBooksByAuthor(String author) {
        ArrayList<Book> books = new ArrayList<>();
        author = author.trim().toUpperCase();
        for (Book book : listOfBooks) {
            if (book.getAuthor().toUpperCase().equals(author)) {
                books.add(book);
            }
        }
        return books;
    }

    // accepts a keyword as an input parameter and returns a list of all books that
    // have that keyword associated with them. This search should not be case
    // sensitive.
    public ArrayList<Book> getAllBooksWithKeyword(String keyword) {
        keyword = keyword.trim().toUpperCase();

        ArrayList<Book> books = new ArrayList<>();

        for (Book book : listOfBooks) {
            for (String bookKeyword : book.getKeywords()) {
                if (bookKeyword.toUpperCase().equals(keyword)) {
                    books.add(book);
                    break;
                }
            }
        }

        return books;
    }

    // accepts a search string as an input parameter and returns a list of all books
    // that contain the search term in the title. This search should not be case
    // sensitive.
    public ArrayList<Book> getAllBooksWithTitleLike(String title) {
        title = title.trim().toUpperCase();

        ArrayList<Book> books = new ArrayList<>();

        for (Book book : listOfBooks) {
            if (book.getTitle().toUpperCase().contains(title)) {
                books.add(book);
            }
        }

        return books;
    }

}