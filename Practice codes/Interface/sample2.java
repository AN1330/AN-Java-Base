interface Playable {
    void playMusic();
}

class Guitar implements Playable {
    public void playMusic() {
        System.out.println("Strumming acoustic guitar chords");
    }
}

class Piano implements Playable {
    public void playMusic() {
        System.out.println("Playing classical piano keys");
    }
}

public class sample2 {
    public static void main(String[] args) {
        Guitar g = new Guitar();
        g.playMusic();

        Piano p = new Piano();
        p.playMusic();
    }
}
