package cinemasystem;

public class Movie {

    private final int id;
    private final String name;
    private final String genre;
    private final double price;

    public Movie(int id, String name, String genre, double price) {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.price = price;
    }

    // TableView reads the values using these getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getGenre() { return genre; }
    public double getPrice() { return price; }
}