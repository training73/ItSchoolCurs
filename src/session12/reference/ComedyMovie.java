package session12.reference;

public class ComedyMovie extends CinemaClass{

    private String comedian;

    public ComedyMovie(String title, int duration, String comedian) {
        super(title, duration);
        this.comedian = comedian;
    }

    @Override
    public void play(){
        System.out.println("Movie is type comedy and it starter");
    }

    public void displayInfoComedy(){
        System.out.println("Comadian name: " + comedian);
    }

    public void makeAudienceLaugh(){
        System.out.println("People are laughing");
    }
}
