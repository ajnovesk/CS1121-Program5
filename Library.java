/**
 * 
 * This class simulates a library collections where you input a list of books and can perform a set of actions 
 * to either see all the books or search for specific books
 * @author Alek Noveskey <ajnovesk@mtu.edu>
 * Class: CS1122, L02
 * @version 1.0
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public class Library {
    private List<Book> books;

    /**
     * Constructs a default library with an empty list
     */
    public Library() {
        this.books = new ArrayList<>();
    }

    /** 
     * Constructs a Library with a list of cetain books and initializes a new list with the books 
     * if there are none it makes an empty list
     * 
     * @param books initial list of books
     */
    public Library(List<Book> books) {
        if (books == null) {
            this.books = new ArrayList<>();
        } else {
            this.books = new ArrayList<>(books);
        }

    }

    /**
     * Reads an inputed file and loads the book collection until there is no more with a specific format of 
     * total num of books then book id, title, author, keywords in that order
     * 
     * @param filename The name of the file that contains the list of books
     * @throws FileNotFoundException if the file name is wrong or does not exist
     */
    public void loadBooks(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))){
            if (!scanner.hasNextLine()) {
                return;
            }
        
            int totBooks = Integer.parseInt(scanner.nextLine().trim());

            for (int i = 0; i < totBooks && scanner.hasNextLine(); i++) {
                int id = Integer.parseInt(scanner.nextLine().trim());
                String title = scanner.nextLine();
                String author = scanner.nextLine();
                List<String> keywords = new ArrayList<>();
                if (scanner.hasNextLine()) {
                    String bookKeywords = scanner.nextLine();
                    if (!bookKeywords.isEmpty()) {
                        String[] splitKeywords = bookKeywords.split(",");
                        for (String kw : splitKeywords) {
                            String trimmed = kw.trim();
                            if (!trimmed.isEmpty()) {
                                keywords.add(trimmed);
                            }
                        }
                    }
                }
                /** creates a new book var with the given identifiers */
                Book book = new Book(title, author, id, keywords);
                this.books.add(book);
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found");
        }
    }

    /**
     * returns all the books that are in the current library
     * 
     * @return list of all books
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(this.books);
    }

     /**
     * removes a book from the current copy of the collection
     * 
     * @param book current book that is inputed
     */
    public void removeBook(Book book) {
        this.books.remove(book);
    }

     /**
     * returns a specific book by its id number unless there is no matching id 
     * 
     * @return the book with the matching id or null if no match
     * @param id id that is inputed
     */
    public Book getBookById(int id) {
        for (Book book : this.books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

     /**
     * returns a list of all the keywords of the books being used in the library
     * 
     * @return list of the keywords
     */
    public List<String> getAllKeywords() {
        List<String> allKeywords = new ArrayList<>();

        for (Book book : this.books) {
            if (book.getKeywords() != null) {
                for (String keyword : book.getKeywords()){
                    if (keyword != null && !allKeywords.contains(keyword)) {
                        allKeywords.add(keyword);
                    }
                }
            }    
        }       
        return allKeywords;
    }

     /**
     * returns all the books in the library that a certain author has written 
     * 
     * @return the books that match the name of author given
     * @param author author being searched for
     */
    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> matches = new ArrayList<>();
        if (author == null) {
            return matches;
        }
        for (Book book : this.books) {
            if (book.getAuthor() != null && book.getAuthor().equalsIgnoreCase(author)) {
            matches.add(book);
            }
        }
        return matches;    
    }

     /**
     * returns all the books in the library that have a certain keyword
     * 
     * @return books that contain the keyword given
     * @param keyword keyword being searched for
     */
    public List<Book> getAllBooksByKeyword(String keyword) {
        List<Book> matches = new ArrayList<>();
        if (keyword == null) {
            return matches;
        }
        for (Book book : this.books) {
            if (book.getKeywords() != null) {
                for (String kw : book.getKeywords()) {
                    if (kw != null && kw.equalsIgnoreCase(keyword)) {
                        matches.add(book);
                        break;
                    }
                }
            }
        }
        return matches;
    }
    
     /**
     * returns all the books with a title that contains a specific word in it
     * 
     * @return books that have a title with a specific word
     * @param word the word that is used to search for certain books
     */
    public List<Book> getAllBooksWithTitleLike(String word) {
        List<Book> matches = new ArrayList<>();
        if (word == null) {
            return matches;
        }
        String lowerWord = word.toLowerCase();
        for (Book book : this.books) {
            if (book.getTitle() != null && book.getTitle().toLowerCase().contains(lowerWord)) {
                matches.add(book);
            }
        }
        return matches;
    }
 }