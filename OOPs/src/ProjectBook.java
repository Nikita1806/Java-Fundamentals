public class ProjectBook {
    static int totalBooks;
    String title;
    String author;
    String isbn;

    boolean isBorrowed;

    static{
        totalBooks = 0;
    }

    {
        totalBooks++;
    }

    ProjectBook(String title, String author, String isbn){       //constructor
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    ProjectBook(String isbn){
           this("Unknown", "Unknown", isbn);
    }

    static int getTotalBooks(){
        return totalBooks;
    }

    void borrowBook(){
        if(isBorrowed){
            System.out.println("Book is already Borrowed.");
        }else{
            this.isBorrowed = true;
            System.out.println("Enjoy the Book.");
        }
    }

    void returnBook(){
        if(isBorrowed){
            this.isBorrowed = false;
            System.out.println("Hope you Enjoyed the Book.");
        }else{
            System.out.println("This book is Already in the Library.");
        }
    }

    public static void main(String[] args){
        ProjectBook designOfThings = new ProjectBook("Design","Author1","1");
        ProjectBook myBook = new ProjectBook("2");
        System.out.println(ProjectBook.getTotalBooks());
        designOfThings.borrowBook();
        myBook.borrowBook();
        designOfThings.borrowBook();
        designOfThings.returnBook();
        designOfThings.returnBook();
    }
}
