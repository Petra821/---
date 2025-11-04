public interface Playable {
    // insert code here
    void play();
}
class MusicPlayer implements Playable {
    public void play() {
        System.out.print("playing..." + SPEED + "x");
    }
}
