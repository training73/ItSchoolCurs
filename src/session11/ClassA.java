package session11;

public class ClassA {
    public void metoda1(){
        System.out.println("1");
    }
    public void metoda2(){
        System.out.println("2");
    }
}

class ClassB extends ClassA{
    public int atribut;

    public ClassB(int atribut){
//        super(); luat ca default
        this.atribut = atribut;
    }
    public void metoda3(){
        System.out.println("3");
    }
    @Override
    public void metoda2(){
        System.out.println("B2");
    }

    public void testM2(){
        super.metoda2();
    }
}

