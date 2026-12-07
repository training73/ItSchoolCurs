package session11;

public class VipTicket extends Ticket{
    private boolean allInclusiv;

    public VipTicket(String movieName, double price, int seatNr, boolean allInclusiv){
        super(movieName,price,seatNr);
        this.allInclusiv = allInclusiv;
    }

    public void applyDiscount(){
        if(allInclusiv == true){
            setPrice( getPrice() / 2  );
        }
    }

    @Override
    public String toString() {
        return "VipTicket{" +
                super.toString() +
                "allInclusiv=" + allInclusiv +
                '}';
    }
}
