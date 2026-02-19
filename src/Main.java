//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Movie movie = new Movie();
        movie.getInformation("Interstellar", "2014",
                "A journey beyond the stars to save humanity.", 701000000);
        System.out.println("Media Type: " + movie.mediaType() + ", " + movie.showMedia());
        Music music = new Music();
        music.getInformation("Thriller", "1982",
                "The best-selling album of all time.", 70000000);
        System.out.println("Media Type: " + music.mediaType() + ", " + music.showMedia());

    }
}