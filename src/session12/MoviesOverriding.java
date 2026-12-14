package session12;

public class MoviesOverriding {
    public void play(){
        System.out.println("Movie play");
    }
}

class ActionMovie extends MoviesOverriding{
    @Override
    public void play(){
        System.out.println("Action Movie play");
    }
}

class HorrorMovie extends MoviesOverriding{
    @Override
    public void play(){
        System.out.println("Horror Movie play");
    }
}

class Cinema{
    static void main() {
        MoviesOverriding movie1 = new MoviesOverriding();
        ActionMovie movie2 = new ActionMovie();
        HorrorMovie movie3 = new HorrorMovie();

        movie1.play();
        movie2.play();
        movie3.play();

        MoviesOverriding movie4 = new ActionMovie();
        movie4.play();
    }
}