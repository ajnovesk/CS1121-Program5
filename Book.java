/**
 * 
 * This class uses various methods to create an interation of a book with a title, id, author, and keywords for sorting inside the Library class
 * @author Alek Noveskey <ajnovesk@mtu.edu>
 * Class: CS1122, L02
 * @version 1.0
 */

import java.util.ArrayList;
import java.util.List;

public class Book {
    /** variables for the title, author, id, and keywords of the specific book */
    private String title;
    private String author;
    private int id;
    private List<String> keywords;

    /**
     * Constructs a default book with blank values for the identifiers
     */
    public Book() {
        this.title = "";
        this.author = "";
        this.id = 0;
        this.keywords = new ArrayList<>();
    }

    /**
     * Constructs a book with the specified identifiers and if there is no keywords it creates an empty list 
     * if ther are keywords it creates a list with those words
     * @param title 
     * @param author
     * @param id
     * @param keywords
     */
    public Book(String title, String author, int id, List<String> keywords) {
        this.title = title;
        this.author = author;
        this.id = id;
        if (keywords == null) {
            this.keywords = new ArrayList<>();
        } else {
            this.keywords = new ArrayList<>(keywords);

        }
    }

    /**
     * returns the title of the current book
     * 
     * @return book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * sets the title of the current book
     * 
     * @param title the title of the new book
     */
    public void setTitle(String title) {
        this.title = title;
    }

      /**
     * returns the author of the current book
     * 
     * @return book author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * sets the author of the current book
     * 
     * @param author the author of the new book
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * returns the id of the current book
     * 
     * @return book id
     */
    public int getId() {
        return id;
    }

    /**
     * sets the id of the current book
     * 
     * @param id the id og the new book 
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * returns the list of keywords for the current book
     * if there is none it creates an empty list
     * 
     * @return book keywords
     */
    public List<String> getKeywords() {
        if (keywords == null) {
            this.keywords = new ArrayList<>();
        }
        return new ArrayList<>(keywords);
    }

    /**
     * sets the keywords for the current book if there is any
     * 
     * @param keywords the keywords of the new book
     */
    public void setKeywords(List<String> keywords) {
        if (keywords == null) {
            this.keywords = new ArrayList<>();
        } else {
            this.keywords = new ArrayList<>(keywords);

        }
    }

}