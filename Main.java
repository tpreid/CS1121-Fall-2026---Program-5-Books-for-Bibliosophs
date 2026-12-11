public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.loadBooks("librarybooks.txt");

        library.getAllBooks().forEach(book -> System.out.println(book.toString() + '\n'));

        System.out.println("\n\n\n\n");
        Book bookTest = library.getBookById(5);
        System.out.println(bookTest);

        System.out.println("\n\n\n\n");
        library.removeBook(bookTest);
        library.getAllBooks().forEach(book -> System.out.println(book.toString() + '\n'));

        System.out.println("\n\n\n\n");
        library.getAllKeywords().forEach(book -> System.out.println(book.toString()));

        System.out.println("\n\n\n\n");
        library.getAllBooksByAuthor("Frank Herbert").forEach(book -> System.out.println(book.toString()));

        System.out.println("\n\n\n\n");
        library.getAllBooksWithKeyword("Adventure").forEach(book -> System.out.println(book.toString()));

        System.out.println("\n\n\n\n");
        library.getAllBooksWithTitleLike("The").forEach(book -> System.out.println(book.toString()));

    }
}