package session11;

public class Ticket {
    private String movieName;
    private double price;
    protected int seatNr;

    public Ticket(String movieName, double price, int seatNr) {
        this.movieName = movieName;
        this.price = price;
        this.seatNr = seatNr;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setSeatNr(int seatNr){
        this.seatNr = seatNr;
    }

    public String getMovieName(){
        return movieName;
    }
    public double getPrice(){
        return price;
    }
    public int getSeatNr(){
        return seatNr;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "movieName='" + movieName + '\'' +
                ", price=" + price +
                ", seatNr=" + seatNr +
                '}';
    }
}
