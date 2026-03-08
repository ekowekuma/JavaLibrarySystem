public class Book {
    private int id;
    private String title;
    private String author;
    private String isbnNumber;
    private int numberOfPages;

    public Book() {
        this.id = 0;
        this.title = "";
        this.author = "";
        this.isbnNumber = "";
        this.numberOfPages = 0;
    }

    public Book(int id, String title, String author, String isbnNumber, int numberOfPages) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbnNumber = isbnNumber;
        this.numberOfPages = numberOfPages;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbnNumber() {
        return isbnNumber;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbnNumber(String isbnNumber) {
        this.isbnNumber = isbnNumber;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public void printBookInfo() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN Number: " + isbnNumber);
        System.out.println("Number of Pages: " + numberOfPages);
        System.out.println("-----------------------------------");
    }
}