
class Book {
    int bookID;
    String title;
    String author;
    double price;

    static int count = 0;

   
    Book(int id, String t, String a, double p) {
        bookID = id;
        title = t;
        author = a;
        price = p;

        count++;
    }

    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }

    // Search by Book ID
    void search(int id) {
        if (bookID == id) {
            System.out.println("Book found by ID:");
            display();
        }
    }

    // Search by Title (Method Overloading)
    void search(String t) {
        if (title.equalsIgnoreCase(t)) {
            System.out.println("Book found by Title:");
            display();
            return;
        }
        System.out.println("Book with given title isnt found!!\n");
    }

  
    Book costlier(Book b) {
        if (price > b.price) {
            return this;
        } else {
            return b;
        }
    }
}

class BookTest {
    public static void main(String[] args) {

        
        Book b1 = new Book(101, "Java Programming", "James", 500);
        Book b2 = new Book(102, "Python Basics", "Guido", 650);
        Book b3 = new Book(103, "C Programming", "Dennis", 400);

        // Display book details
        System.out.println("Book Details:");

        b1.display();
        b2.display();
        b3.display();


        System.out.println("Searching by Book ID:");
        b1.search(101);


        System.out.println("Searching by Title:");
        b2.search("Python adv");

  
        System.out.println("Costlier Book:");
        Book result = b1.costlier(b2);
        result.display();

        
        System.out.println("Total Books Created: " + Book.count);
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}
