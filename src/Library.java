public class Library {
    private String libraryName;
    private Book[] books;

    public Library(String libraryName, Book[] books) {
        this.libraryName = libraryName;
        this.books = books;
    }

    public String getLibraryName() {
        return libraryName;
    }

    public void setLibraryName(String libraryName) {
        this.libraryName = libraryName;
    }

    public Book[] getBooks() {
        return books;
    }

    public void setBooks(Book[] books) {
        this.books = books;
    }
int bookCount = 0;
    public void addBook(Book book){
        if(bookCount < books.length){
            books[bookCount] = book;
            bookCount++;
        }else {
            System.out.println("Массив полон! Невозможно добавить новое книги");
        }
    }
    public void printAllBooks(){
        System.out.println("---- Все книги ----");
        for (int i = 0; i < bookCount; i++) {
            books[i].printInfo();
            System.out.println();
        }
    }

    public int countBook() {
        int count = 0;
        for (Book book : books) {
            if (book != null) {
                count++;
            }
        }
        return count;
    }

    public Book findOldBook(){
        Book oldBook = null;
        for (Book book : books){
            if(book != null){
            if(oldBook == null || book.getYear() < oldBook.getYear() ) {
                oldBook = book;
            }
            }
        }
        return oldBook;
    }

}
