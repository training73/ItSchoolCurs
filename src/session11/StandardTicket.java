package session11;

public class StandardTicket extends Ticket {
    private double discount;

    public StandardTicket(String movieName, double price, int seatNr, double discount){
        super(movieName, price, seatNr);
        this.discount = discount;
    }

    public void applyDiscount(){
        double noulPret;
        noulPret = getPrice() * (1 - discount / 100);
        System.out.println(noulPret);
        setPrice(noulPret);
    }

    @Override
    public String toString() {
        return "StandardTicket{" +
                super.toString() +
                "discount=" + discount +
                '}';
    }
}
