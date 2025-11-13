abstract class Instrument {
    abstract void play();
    abstract void tune();
}
class Glockenspiel extends Instrument {
    void play(){ System.out.println("Glockenspiel plays bright tones"); }
    void tune(){ System.out.println("Glockenspiel tuned"); }
}
class Violin extends Instrument {
    void play(){ System.out.println("Violin plays melody"); }
    void tune(){ System.out.println("Violin tuned"); }
}
public class Main23 {
    public static void main(String[] args) {
        new Glockenspiel().play();
        new Glockenspiel().tune();
        new Violin().play();
    }
}
