public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // ---------- Artist: обычные ----------
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("Artist toString", a.toString().equals("Aru Nova (pop, since 2018)"));
        check("Artist isActiveIn 2020", a.isActiveIn(2020));
        check("Artist isActiveIn 2010 is false", !a.isActiveIn(2010));

        // ---------- Artist: граничные ----------
        check("Artist year 1900 kept", new Artist("A", "g", 1900).getDebutYear() == 1900);
        check("Artist year 2026 kept", new Artist("A", "g", 2026).getDebutYear() == 2026);
        check("Artist year 1899 becomes 0", new Artist("A", "g", 1899).getDebutYear() == 0);
        check("Artist year 2027 becomes 0", new Artist("A", "g", 2027).getDebutYear() == 0);

        // ---------- Artist: невалидные ----------
        Artist bad = new Artist(null, "  ", 0);
        check("Artist null name", bad.getName().equals("Unknown artist"));
        check("Artist blank genre", bad.getGenre().equals("other"));
        check("Artist unknown year toString", bad.toString().equals("Unknown artist (other)"));
        check("Artist unknown year isActiveIn false", !bad.isActiveIn(2020));

        // ---------- Song: обычные ----------
        Song s = new Song("Test", a, 185);
        check("Song duration 3:05", s.duration().equals("3:05"));
        check("Song like without play is false", !s.like());
        s.play();
        check("Song like after play is true", s.like());
        check("Song second like is false", !s.like());
        check("Song likeRate 1.0", Math.abs(s.likeRate() - 1.0) < 0.0001);
        s.play();
        check("Song likeRate 0.5", Math.abs(s.likeRate() - 0.5) < 0.0001);

        // ---------- Song: граничные ----------
        check("Song seconds 1 kept", new Song("T", a, 1).getSeconds() == 1);
        check("Song seconds 3600 kept", new Song("T", a, 3600).getSeconds() == 3600);
        check("Song seconds 0 becomes 0", new Song("T", a, 0).getSeconds() == 0);
        check("Song seconds 3601 becomes 0", new Song("T", a, 3601).getSeconds() == 0);

        // ---------- Song: невалидные ----------
        Song badSong = new Song(null, null, -5);
        check("Song null title", badSong.getTitle().equals("Untitled"));
        check("Song null artist", badSong.getArtist().getName().equals("Unknown artist"));
        check("Song unknown duration", badSong.duration().equals("-:--"));
        check("Song likeRate without plays is 0.0", badSong.likeRate() == 0.0);

        // ---------- Playlist: обычные ----------
        Song x = new Song("X", a, 100);
        Song y = new Song("Y", a, 200);
        Song z = new Song("Z", a, 300);
        Playlist p = new Playlist("Mix", 5);
        check("Playlist add x", p.add(x));
        check("Playlist add y", p.add(y));
        check("Playlist add z", p.add(z));
        check("Playlist count 3", p.getCount() == 3);
        check("Playlist totalSeconds 600", p.totalSeconds() == 600);
        check("Playlist moveUp(2) swaps", p.moveUp(2) && p.get(1) == z && p.get(2) == y);
        Song removed = p.remove(0);
        check("Playlist remove returns song", removed == x);
        check("Playlist remove shifts left", p.get(0) == z && p.getCount() == 2);
        check("Playlist remove frees last cell", p.get(2) == null);

        // ---------- Playlist: граничные ----------
        check("Playlist capacity 0 becomes 1", new Playlist("P", 0).getCapacity() == 1);
        check("Playlist capacity 500 becomes 100", new Playlist("P", 500).getCapacity() == 100);
        check("Playlist moveUp(0) is false", !p.moveUp(0));
        Playlist tiny = new Playlist("Tiny", 1);
        tiny.add(x);
        check("Playlist add to full is false", !tiny.add(y));

        // ---------- Playlist: невалидные ----------
        check("Playlist null name", new Playlist(null, 3).getName().equals("New playlist"));
        check("Playlist add null is false", !p.add(null));
        check("Playlist add duplicate is false", !p.add(z));
        check("Playlist remove bad index is null", p.remove(-1) == null && p.remove(99) == null);
        check("Playlist get bad index is null", p.get(-1) == null && p.get(99) == null);
        check("Playlist mostPlayed on empty is null", new Playlist("E", 2).mostPlayed() == null);

        // ---------- mostPlayed ----------
        Playlist m = new Playlist("M", 3);
        Song m1 = new Song("M1", a, 100);
        Song m2 = new Song("M2", a, 100);
        m.add(m1);
        m.add(m2);
        m1.play();
        m2.play();
        check("mostPlayed on tie returns first", m.mostPlayed() == m1);
        m2.play();
        check("mostPlayed returns song with most plays", m.mostPlayed() == m2);

        // ---------- getSongs: копия ----------
        Song[] copy = m.getSongs();
        check("getSongs length equals count", copy.length == m.getCount());
        copy[0] = null;
        check("getSongs is a copy", m.get(0) == m1);

        System.out.println();
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}

