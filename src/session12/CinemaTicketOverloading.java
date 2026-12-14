package session12;

import session12.reference.CinemaClass;
import session12.reference.ComedyMovie;

public class CinemaTicketOverloading {

    public void buyTicket(String movieName){
        System.out.println("Am cumparat un bilet pentru filmul: " + movieName);
    }

    public void buyTicket(String movieName, int numarLoc){
        System.out.println("Am cumparat un bilet pentru filmul: " + movieName + " pe locul: " + numarLoc);
    }

    public void buyTicket(String movieName, int numarLoc, boolean vipTicket){
        System.out.println("Am cumparat un bilet pentru filmul: " + movieName + " pe locul: " + numarLoc + " cu tipul biletului vip?: " + vipTicket);
    }

    public void buyTicket(int cod){
        System.out.println("Am cumparat ticketul cu codul: " + cod);
    }

    static void main() {
        CinemaTicketOverloading bilet1 = new CinemaTicketOverloading();
        bilet1.buyTicket("Conjuring");
        bilet1.buyTicket("The nun", 54);
        bilet1.buyTicket("Inception", 72, true);
        bilet1.buyTicket(9872);
    }

}
