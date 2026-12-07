package session11;

public class CinemaDemo {

    static void main() {
        Ticket t = new Ticket("GOT", 25.90, 13);
        System.out.println(t.toString());

        StandardTicket st = new StandardTicket("Avatar 3", 30.2, 27, 10);
        System.out.println(st.toString());
        st.applyDiscount();
        System.out.println(st.toString());

        VipTicket vt = new VipTicket("Inception", 50, 52, true);
        System.out.println(vt.toString());
        vt.applyDiscount();
        System.out.println(vt.toString());
    }

}
