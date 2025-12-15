public class Album {
    private String name;
    private int length;
    private Genre genre;
    private Artist artist;

    public Album(String name, int length, Genre genre, Artist artist) {
        this.name = name;
        this.length = length;
        this.genre = genre;
        this.artist = artist;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    @Override
    public String toString() {
        return name + " - " + artist.getName() + 
               " [" + genre + ", " + length + " min]";
    }
}
