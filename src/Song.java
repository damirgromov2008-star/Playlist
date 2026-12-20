public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;
    public Song(String title, Artist artist, int seconds) {
        this.title = (title == null || title.isBlank()) ? "Untitled" : title;
        this.artist = (artist == null) ? new Artist(null, null, 0) : artist;
        this.seconds = (seconds >= 1 && seconds <= 3600) ? seconds : 0;
    }
    public String getTitle(){
        return title;
    }
    public Artist getArtist(){
        return artist;
    }
    public int getSeconds(){
        return seconds;
    }
    public int getPlays(){
        return plays;
    }
    public int getLikes(){
        return likes;
    }
    void play(){
        plays++;
    }
    boolean like(){
        if (likes == plays){
            return false;
        }
        likes++;
        return true;
    }
    double likeRate() {
        if (plays > 0) {
            return (double) likes / plays;
        }
        return 0;
    }
     String duration(){
        if (seconds == 0){
            return "-:--";
        }
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }
    @Override
    public String toString() {
        return title + " - " + artist.getName() + " (" + duration() + "), plays: " + plays + ", likes: " + likes;
    }

}
