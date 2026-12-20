public class Playlist {
    final String name;
    final Song[] songs;
    private int count;

    Playlist(String name, int capacity) {
        this.name = (name == null || name.isBlank()) ? name = "New playlist" : name;
        if (capacity < 1) {
            capacity = 1;
        }
        if (capacity > 100) {
            capacity = 100;
        }
        this.song = new Song[capacity];
    }
    public String getName(){
        return name;
    }
    public int getCount(){
        return count;
    }
    public int getCapacity(){
        return songs.length;
    }
    Song get(int  index){
        if (index < 0 || index >= count){
            return null;
        }
        return songs[index];
    }
    public boolean add(Song s) {
        if (s == null || count == songs.length) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (songs[i] == s) {
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }
}
