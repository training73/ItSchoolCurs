package session13;

interface Purchasable{
    void purchase();
}

interface Playable{
    static final int something = 0;
    void playBook();
    void pauseBook();

    default void metoda(){
        System.out.println("Metoda default");
    }
}


abstract class Book{
    public String title;
    public String author;
    public double price;

    public Book(String title, String author, double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public final void displayInfo(){
        System.out.println("Book details: title: " + title + " author: " + author + " price: " + price);
    }

    public abstract double calculatePrice();
}

class PrintableBook extends Book implements Purchasable{
    private int nrOfPages;

    public PrintableBook(String title, String author, double price, int nrOfPages){
        super(title, author, price);
        this.nrOfPages = nrOfPages;
    }

    @Override
    public double calculatePrice() {
        return nrOfPages * price;
    }

    @Override
    public void purchase() {
        System.out.println("this book can be purchase");
    }
}

final class AudioBook extends Book implements Playable, Purchasable{

    public int duration;

    public AudioBook(String title, String author, double price, int duration) {
        super(title, author, price);
        this.duration = duration;
    }

    @Override
    public double calculatePrice(){
        System.out.println("this is a price for app subscription");
        return price;
    }

    @Override
    public void playBook() {
        System.out.println("Book is playing");
    }

    @Override
    public void pauseBook() {
        System.out.println("Book is paused");
    }

    @Override
    public void purchase() {
        System.out.println("this is my audio book now");
    }

//    @Override     'displayInfo()' cannot override 'displayInfo()' in 'session13.Book'; overridden method is final
//    public void displayInfo(){
//        System.out.println("something");
//    }
}


//class MiniAudioBook extends AudioBook{ }    Cannot inherit from final class 'session13.AudioBook'

public class CompleteAbstractDemo {
    static void main(String[] args) {
        PrintableBook pBook = new PrintableBook("Red Rissing", "Unknown", 100.0, 500);
        pBook.displayInfo();
        pBook.purchase();
        System.out.println(pBook.calculatePrice());


        AudioBook aBook = new AudioBook("Let them", "Unknown", 30, 340);
        aBook.playBook();
        aBook.pauseBook();
        aBook.displayInfo();
        aBook.purchase();
        aBook.metoda();


    }
}
