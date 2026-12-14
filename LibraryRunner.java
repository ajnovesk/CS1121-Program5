/**
 * 
 * This class is used to run the Library class to perform the methods inside said class
 * @author Alek Noveskey <ajnovesk@mtu.edu>
 * Class: CS1122, L02
 * @version 1.0
 */
import java.util.List;
import java.util.Scanner;

public class LibraryRunner {
     /**
     * Asks user for file name then loads the books in said file and creates a new library with those. 
     * It then prompts the user which method they would like to perform and uses a switch to imediately run the method or exit the program if done.
     * 
     * @param args
     */
    public static void main(String[] args) {
        /** Scanner for the file name */
        Scanner input = new Scanner(System.in);
        System.out.print("Enter file name: ");
        /** Variable for the filname inputed */
        String filename = input.nextLine();

        /** New Library var to use for runner */
        Library library = new Library();
        library.loadBooks(filename);
        /** var to determine if the program is running or not */
        boolean running = true;

        while (running == true) {
            System.out.println("How would you like to search?");
            System.out.println("1. Show all books");
            System.out.println("2. Show all keywords");
            System.out.println("3. by Id");
            System.out.println("4. By Author");
            System.out.println("5. By keyword");
            System.out.println("6. With title like");
            System.out.println("7. Remove book");
            System.out.println("0. Quit");

            /** var for the scanner input to use for switch statement */
            String choice = input.nextLine().trim();

            switch(choice) {
                case "1":
                    printBooks(library.getAllBooks());
                    break;

                case "2":
                    List<String> keywords = library.getAllKeywords();
                    System.out.println(keywords.size());
                    for (String kw : keywords) {
                        System.out.println(kw);
                    }
                    break;
                case "3":
                     System.out.print("Enter book ID: ");
                    int id = Integer.parseInt(input.nextLine().trim());
                    Book match = library.getBookById(id);
                    if (match != null) {
                        printBooks(List.of(match));
                    } else {
                        System.out.println("No book found with ID " + id);
                    }
                    break;

                case "4":
                    System.out.print("Enter author name: ");
                    String author = input.nextLine();
                    printBooks(library.getAllBooksByAuthor(author));
                    break;

                case "5":
                    System.out.print("Enter keyword: ");
                    String keyword = input.nextLine();
                    printBooks(library.getAllBooksByKeyword(keyword));
                    break;

                case "6":
                    System.out.print("Enter title search word: ");
                    String titleWord = input.nextLine();
                    printBooks(library.getAllBooksWithTitleLike(titleWord));
                    break;

                case "7":
                    System.out.print("Enter ID of book to remove: ");
                    int removeId = Integer.parseInt(input.nextLine().trim());
                    Book removed = library.getBookById(removeId);
                    if (removed != null) {
                        library.removeBook(removed);
                        System.out.println("Removed: " + removed.getTitle());
                    } else {
                        System.out.println("No book found with ID " + removeId);
                    }
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        input.close();
    }

     /**
     * prints out the books that the method is specifying whether its all or only certain ones and prints using the formula in loadBooks
     * 
     * @param books the books that are being printed based on method used
     */
    private static void printBooks(List<Book> books) {
        System.out.println(books.size());
        for (Book book : books) {
            System.out.println(book.getId());
            System.out.println(book.getTitle());
            System.out.println(book.getAuthor());
            System.out.println(String.join(",", book.getKeywords()));
        }
    }
}

            

        

