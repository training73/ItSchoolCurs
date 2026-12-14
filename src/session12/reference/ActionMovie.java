package session12.reference;

public class ActionMovie extends CinemaClass{
    public int explotions;
    private boolean hasExplotion;

    public ActionMovie(String title, int duration, int explotions, boolean hasExplotion) {
        super(title, duration);
        this.explotions = explotions;
        this.hasExplotion = hasExplotion;
    }

    @Override
    public void play(){

        System.out.println("Action has started with explaotions? " + hasExplotion);
    }

    public void performStuns(){
        System.out.println("Stuns performed");
    }

    public void displayInfoActionMovie(){
        System.out.println("explotions in movie: " + explotions);
        System.out.println("this movie has explosions? " + hasExplotion);
    }
}
