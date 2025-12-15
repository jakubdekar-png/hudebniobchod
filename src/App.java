import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        
     MusicStore store = new MusicStore(10);
        
        
        
        Artist beatles = new Artist("The Beatles", "United Kingdom");
        Artist ironMaiden = new Artist("Iron Maiden", "United Kingdom");
        Artist tupac = new Artist("2Pac", "USA");
        Artist ledZeppelin = new Artist("Led Zeppelin", "United Kingdom");
        Artist kendrick = new Artist("Kendrick Lamar", "USA");
        
       
        Album album1 = new Album("Abbey Road", 47, Genre.ROCK, beatles);
        Album album2 = new Album("The Number of the Beast", 40, Genre.METAL, ironMaiden);
        Album album3 = new Album("All Eyez on Me", 132, Genre.HIPHOP, tupac);
        Album album4 = new Album("Led Zeppelin IV", 42, Genre.ROCK, ledZeppelin);
        Album album5 = new Album("Good Kid M.A.A.D City", 68, Genre.HIPHOP, kendrick);
        Album album6 = new Album("Physical Graffiti", 82, Genre.ROCK, ledZeppelin);
        Album album7 = new Album("Powerslave", 51, Genre.METAL, ironMaiden);
        
        
        System.out.println("Test 1: Pridavani album");
        store.addAlbum(album1);
        store.addAlbum(album2);
        store.addAlbum(album3);
        store.addAlbum(album4);
        store.addAlbum(album5);
        store.addAlbum(album6);
        store.addAlbum(album7);
        
        
        System.out.println("\nTest 2: Vypis vsech alb");
        store.printAllAlbums();
        
       
        System.out.println("Test 3: Nejdelsi album");
        Album longest = store.getLongestAlbum();
        if (longest != null) {
            System.out.println("Nejdelsi album: " + longest);
        } else {
            System.out.println("V obchode nejsou zadna alba.");
        }
        
        
        System.out.println("\nTest 4: Vyhledani alba podle nazvu ---");
        String searchName = "Abbey Road";
        Album found = store.getAlbumByName(searchName);
        if (found != null) {
            System.out.println("Nalezeno: " + found);
        } else {
            System.out.println("Album \"" + searchName + "\" nebylo nalezeno.");
        }
        
        
        String notFound = "Neexistujici Album";
        Album notFoundAlbum = store.getAlbumByName(notFound);
        if (notFoundAlbum == null) {
            System.out.println("Album \"" + notFound + "\" nebylo nalezeno.");
        }
        
        
        System.out.println("\nTest 5: Vyhledani alb podle zanru");
        Genre searchGenre = Genre.ROCK;
        ArrayList<Album> rockAlbums = store.getAlbumsByGenre(searchGenre);
        System.out.println("Alba zanru " + searchGenre + " (" + rockAlbums.size() + "):");
        for (Album album : rockAlbums) {
            System.out.println("  - " + album);
        }
        
        Genre searchGenre2 = Genre.HIPHOP;
        ArrayList<Album> hiphopAlbums = store.getAlbumsByGenre(searchGenre2);
        System.out.println("\nAlba zanru " + searchGenre2 + " (" + hiphopAlbums.size() + "):");
        for (Album album : hiphopAlbums) {
            System.out.println("  - " + album);
        }
        
        Genre searchGenre3 = Genre.POP;
        ArrayList<Album> popAlbums = store.getAlbumsByGenre(searchGenre3);
        System.out.println("\nAlba zanru " + searchGenre3 + " (" + popAlbums.size() + "):");
        if (popAlbums.isEmpty()) {
            System.out.println("  Zadna alba tohoto zanru.");
        }
        
        
        System.out.println("\nTest 6: Test kapacity obchodu");
        Album album8 = new Album("To Pimp a Butterfly", 79, Genre.HIPHOP, kendrick);
        Album album9 = new Album("DAMN", 55, Genre.HIPHOP, kendrick);
        Album album10 = new Album("Sgt Pepper's", 40, Genre.ROCK, beatles);
        Album album11 = new Album("Revolver", 35, Genre.ROCK, beatles);
        
        store.addAlbum(album8);
        store.addAlbum(album9);
        store.addAlbum(album10);
        store.addAlbum(album11); // Toto album by nemelo byt pridano (kapacita 10)
        
        System.out.println("\n-Finalni stav obchodu");
        store.printAllAlbums();
    }
}
