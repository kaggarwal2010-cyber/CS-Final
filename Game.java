public class Game {
    private String title;
    private String publisher;
    private String genre;
    private int releaseYear;
    private double globalSales;
    private double criticScore;

    //Creating the game object
    public Game(String title, String publisher, String genre,
            int releaseYear, double globalSales, double criticScore) {
            this.title = title;
            this.publisher = publisher;
            this.genre = genre;
            this.releaseYear = releaseYear;
            this.globalSales = globalSales;
            this.criticScore = criticScore;
}

    //returning all the values
    public String getTitle() {
        return title;
    }
    public String getPublisher() {
        return publisher;
    }
    public String getGenre() {
        return genre;
    }
    public int getReleaseYear() {
        return releaseYear;
    }
    public double getGlobalSales() {        
        return globalSales;
    }
    public double getCriticScore() {
        return criticScore;
    }

    @Override
    public String toString() {
        return String.format(
            "%s (%d) | %s | %s | Sales: $%.2fM | Score: %.1f",
            title, releaseYear, publisher, genre, globalSales, criticScore
        );
    }
}