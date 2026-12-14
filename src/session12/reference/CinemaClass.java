package session12.reference;

public class CinemaClass {

    protected String title;
    protected int duration;

    public CinemaClass(String title, int duration){
        this.title = title;
        this.duration = duration;
    }

    public void play(){
        System.out.println("Playing movie: " + title);
    }

    public void displayInfo(){
        System.out.println("title: " + title);
        System.out.println("duration: " + duration);
    }

    public void stop(){
        System.out.println("Movie stoped");
    }
}
