package tp3IntroOOP;

public class Main {
	
	    public static void main(String[] args) {

	        // A. Create book1 via the PARAMETERIZED constructor
	        Book book1 = new Book("Clean Code", "Robert C. Martin", 3200.0, 2008, 450);

	        // B. Create book2 via the DEFAULT constructor + setters
	       Book book2 = new Book();
	       // book2.setTitle("Effective Java");//
	       // book2.setAuthor("Joshua Bloch");//
	       // book2.setPrice(4500.0);//
	       // book2.setYear(2018);//

	        // C. Display both
	        System.out.println("=== Book 1 ===");
	        book1.displayInfo();
	        System.out.println("=== Book 2 ===");
	        book2.displayInfo();

	        // D. Test VALIDATION -- these should be REJECTED
	        System.out.println("\n--- Testing validation ---");
	        book1.setPrice(-500.0);    // Invalid price
	        book1.setYear(1200);       // Invalid year
	        book1.setTitle("");        // Invalid title
	        book1.setAuthor(null);     // Invalid author

	        // E. Valid changes should be accepted
	        book1.setPrice(2900.0);    // Accepted
	        System.out.println("\n=== Book 1 after valid price update ===");
	        book1.displayInfo();

	        // F. isRecent() behavior
	        System.out.println("Is Book 1 recent? " + book1.isRecent());
	        System.out.println("Is Book 2 recent? " + book2.isRecent());

	        // G. Copy constructor
	        Book book3 = new Book(book1);
	        book3.setTitle("Clean Code (2nd Edition)");
	        System.out.println("\n=== Book 3 (copy of Book 1) ===");
	        book3.displayInfo();
	        // task 2
            System.out.println("\n===Book 4 ===");
            Book book4 = new Book("Atomic habits", "James Clear", 2500.0, 2018, 320);
            book4.displayInfo();
         // Task 3: Full Validation Test on book4
            System.out.println("\n--- Task 3: Testing invalid values on book4 ---");
            
            book4.setPages(0);
            book4.displayInfo();

            book4.setPages(-10);
            book4.displayInfo();

            book4.setYear(2050);
            book4.displayInfo();

            System.out.println("\n--- Testing valid values on book4 ---");
            book4.setPages(400);
            book4.setYear(2022);
            book4.displayInfo();
         // Task 4
            System.out.println("\n--- Task 4: Checking long books ---");
            System.out.println(book1.getTitle() + " is long? " + book1.isLongBook());
            System.out.println(book2.getTitle() + " is long? " + book2.isLongBook());
            System.out.println(book3.getTitle() + " is long? " + book3.isLongBook());
            System.out.println(book4.getTitle() + " is long? " + book4.isLongBook());
	        // H. Static counter
	        System.out.println("Total books created: " + Book.getBookCount());
	    }
	}


