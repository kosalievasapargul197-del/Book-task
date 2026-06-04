//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Library library = new Library("Эделвейс", new Book[5]);

        FictionBook f1 = new FictionBook("Гарри Потер","Дж.К.Роулинг",1997,"Fantasy");
        FictionBook f2 = new FictionBook("Маленький принц", "Антуан де Сент-Экзюпери", 1943,"Fantasy");

        EducationalBook e1 = new EducationalBook("Java basics", "John Smit",2002,"Programing");
        EducationalBook e2 = new EducationalBook("Sapiens: A Brief History of Humankind", "Yuval Noah Harari", 2011, "History");

        library.addBook(f1);
        library.addBook(f2);
        library.addBook(e1);
        library.addBook(e2);

        System.out.println(" ---- Вывод информации обо всех книгах ----");
        library.printAllBooks();
        System.out.println(" ---- Подсчет общего количества книг ----");
        int totalBk = library.countBook();
        System.out.println("Кол-во книг в библиотеке: "+totalBk);
        System.out.println(" ---- Поиск самой старой книги ----");
        Book oldBook = library.findOldBook();
          oldBook.printInfo();
    }
}