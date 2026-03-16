import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    
    // CORRECCIÓN BUG #1: Validar ISBN antes de añadir
    public void addBook(Book book) {
        if (findBookByIsbn(book.getIsbn()) == null) {
            books.add(book);
        }
    }

    // Nuevo método necesario
    public Book findBookByIsbn(Object isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) return book;
        }
        return null;
    }
    
    // CORRECCIÓN BUG #2: Mayúsculas y Minúsculas
    public Book findBookByTitle(String title) {
        for (Book book : books) {
            // equalsIgnoreCase para ignorar mayúsculas/minúsculas
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }
}