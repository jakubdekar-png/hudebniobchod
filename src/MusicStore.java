import java.util.ArrayList;

public class MusicStore {
    private ArrayList<Album> albums;
    private int capacity;

    public MusicStore(int capacity) {
        this.capacity = capacity;
        this.albums = new ArrayList<>();
    }

    public void addAlbum(Album album) {
        if (albums.size() < capacity) {
            albums.add(album);
            System.out.println("Album \"" + album.getName() + "\" bylo pridano do obchodu.");
        } else {
            System.out.println("Nelze pridat album \"" + album.getName() + 
                             "\" - obchod je plny (kapacita: " + capacity + ").");
        }
    }

    public void printAllAlbums() {
        if (albums.isEmpty()) {
            System.out.println("V obchode nejsou zadna alba.");
            return;
        }
        
        System.out.println("\nAlba v obchode");
        for (int i = 0; i < albums.size(); i++) {
            System.out.println((i + 1) + ". " + albums.get(i));
        }
        System.out.println("Celkem: " + albums.size() + "/" + capacity + " alb\n");
    }

    public Album getLongestAlbum() {
        if (albums.isEmpty()) {
            return null;
        }
        
        Album longest = albums.get(0);
        for (Album album : albums) {
            if (album.getLength() > longest.getLength()) {
                longest = album;
            }
        }
        return longest;
    }

    public Album getAlbumByName(String name) {
        for (Album album : albums) {
            if (album.getName().equalsIgnoreCase(name)) {
                return album;
            }
        }
        return null;
    }

    public ArrayList<Album> getAlbumsByGenre(Genre genre) {
        ArrayList<Album> result = new ArrayList<>();
        for (Album album : albums) {
            if (album.getGenre() == genre) {
                result.add(album);
            }
        }
        return result;
    }
}
