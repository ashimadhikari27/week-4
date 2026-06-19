class Song {
    String title;
    String artist;

    Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    void play() {
        System.out.println("Playing: " + title + " by " + artist);
    }
}

class PopSong extends Song {
    PopSong(String title, String artist) {
        super(title, artist);
    }

    @Override
    void play() {
        System.out.println(" " + title + " by " + artist + " - Catchy beats and uplifting vibes!");
    }
}

class RockSong extends Song {
    RockSong(String title, String artist) {
        super(title, artist);
    }

    @Override
    void play() {
        System.out.println(" " + title + " by " + artist + " - Heavy guitar riffs and powerful drums!");
    }
}

class JazzSong extends Song {
    JazzSong(String title, String artist) {
        super(title, artist);
    }

    @Override
    void play() {
        System.out.println(" " + title + " by " + artist + " - Smooth saxophone and improvised melodies!");
    }
}

public class MusicApp {
    public static void main(String[] args) {
        Song[] playlist = {
            new PopSong("Jhorle Hajur", "Bishnu Majhi"),
            new RockSong("lalala", "Vetn"),
            new JazzSong("Lai Bari Lai", "VKE"),
            new PopSong("Mooskaan", "Sajan Dai")
        };

        System.out.println("=== Now Playing Playlist ===");
        for (Song song : playlist) {
            song.play();
        }
    }
}
