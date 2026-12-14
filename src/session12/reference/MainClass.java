package session12.reference;

import com.sun.tools.javac.Main;

public class MainClass{

    static void main() {

        CinemaClass movie = new ActionMovie("Inception", 180,5, true);
        movie.displayInfo();
        movie.play();
        movie.stop();
//        movie.performStuns(); nu am access

        ActionMovie movie2 = new ActionMovie("Inception", 180,5, true);
        movie2.displayInfoActionMovie();
        movie2.performStuns();
        movie2.play();

        CinemaClass movie3 = movie2; //upscating
        ActionMovie actionMovie = (ActionMovie) movie3;
        actionMovie.performStuns();
        actionMovie.displayInfoActionMovie();

        System.out.println(" ----------- COMEDY Below ----------");

        CinemaClass comedyMovie = new ComedyMovie("The office", 20000, "comadian");
//        comedyMovie.makeAudienceLaugh(); nu avem access
        ComedyMovie comedyMovie2 = (ComedyMovie)comedyMovie;
        comedyMovie2.makeAudienceLaugh();

        ComedyMovie comedie = new ComedyMovie("The office", 20000, "comadian");
        CinemaClass cinema = comedie;

    }
}
