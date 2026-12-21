public class Main {
    public static void main(String[] args) {

        Artist kanye = new Artist("Kanye", "hip hop", 2004);
        Artist tame = new Artist("Tame Impala", "psychedelic rock", 2007);

        Song s1 = new Song("Damir", kanye, 180);
        Song s2 = new Song("Stronger", kanye, 312);
        Song s3 = new Song("The Less I Know the Better", tame, 216);
        Song s4 = new Song("Let It Happen", tame, 467);
        Song s5 = new Song("Borderline", tame, 237);

        System.out.println("Artists and songs:");
        System.out.println(kanye);
        System.out.println(tame);
        System.out.println(s1);
        System.out.println("s1 and s2 have the same artist object: "
                + (s1.getArtist() == s2.getArtist()));

        Artist badArtist = new Artist("   ", null, 1500);
        Song badSong = new Song(null, null, -5);
        System.out.println();
        System.out.println("Invalid data:");
        System.out.println(badArtist);
        System.out.println(badSong);

        Playlist p1 = new Playlist("My mix", 10);
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p1.add(s4);
        Playlist p2 = new Playlist("Chill", 3);
        p2.add(s3);
        p2.add(s5);

        p1.playAll();
        p1.playAll();
        p1.playAll();
        p2.playAll();

        // likes
        s3.like();
        s3.like();
        s1.like();
        System.out.println();
        System.out.println("Like rule (one like per play), song s5 has 1 play:");
        System.out.println("First like: " + s5.like() + " (expected true)");
        System.out.println("Second like: " + s5.like() + " (expected false)");

        System.out.println();
        System.out.println("Reports:");
        p1.printReport();
        System.out.println();
        p2.printReport();

        System.out.println();
        System.out.println("Shared song:");
        System.out.println("Same object in both playlists: " + (p1.get(2) == p2.get(0)));
        System.out.println("Plays in p1: " + p1.get(2).getPlays()
                + ", plays in p2: " + p2.get(0).getPlays());

        System.out.println();
        System.out.println("moveUp, remove, mostPlayed:");
        System.out.println("moveUp(3): " + p1.moveUp(3));
        System.out.println("moveUp(0): " + p1.moveUp(0));
        Song removed = p1.remove(0);
        System.out.println("Removed: " + removed);
        p1.printReport();
        System.out.println("Most played: " + p1.mostPlayed());

        System.out.println();
        System.out.println("getSongs() returns a copy:");
        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("The copy was changed, but the first song in the playlist is: "
                + p1.get(0));
        System.out.println("Songs in the playlist: " + p1.getCount());
    }
}