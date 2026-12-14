public class GameAnalyzer {
    private Game[] games;

    /**
     * Constructs a GameAnalyzer by converting the parallel arrays in KaggleGameData
     * into a single 1D array of Game objects.
     */
    public GameAnalyzer() {
        games = new Game[KaggleGameData.TITLES.length];
        for (int i = 0; i < games.length; i++) {    
            games[i] = new Game(
                KaggleGameData.TITLES[i],
                KaggleGameData.PUBLISHERS[i],
                KaggleGameData.GENRES[i],
                KaggleGameData.RELEASE_YEARS[i],
                KaggleGameData.GLOBAL_SALES_MILLIONS[i],
                KaggleGameData.CRITIC_SCORES[i]
            );
}
    }

    /**
     * Returns the Game with the SECOND highest global sales in the dataset.
     */
    public Game getSecondHighestSales() {
        Game highest = games[0];
        Game secondHighest = games[0];

        for (int i = 1; i < games.length; i++) {
            if (games[i].getGlobalSales() > highest.getGlobalSales()) {
                secondHighest = highest;
                highest = games[i];
            } else if (games[i].getGlobalSales() > secondHighest.getGlobalSales()) {
                secondHighest = games[i];
            }
        }
        return secondHighest;
    }

    /**
     * Counts how many games contain the given keyword in their genre (case-insensitive).
     * Example: keyword "rpg" should match "RPG" and "Action RPG".
     */
    public int countByGenreKeyword(String keyword) {
        int count = 0;
        for (int i = 0; i < games.length; i++) {
            if (games[i].getGenre().toLowerCase().indexOf(keyword.toLowerCase()) != -1) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average critic score for games released in a given decade
     * (e.g., decade = 2010 covers years 2010 through 2019 inclusive).
     * Returns 0.0 if no games were released in that decade.
     */
    public double getAverageScoreByDecade(int decadeStart) {
        double totalScore = 0; 
	int count = 0;

        for (int i = 0; i < games.length; i++) {
            int year = games[i].getReleaseYear();
            if (year >= decadeStart && year <= decadeStart + 9) {
                totalScore += games[i].getCriticScore();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
	return (double) totalScore / count;
    }

    // =========================================================================
    // TODO: STUDENT ANALYTICAL METHODS (Write from scratch below)
    // =========================================================================
    //The next decade's first year was included, so I changed the decadeStart + 10 to decadeStart + 9 in the if statement above.
    // Also there was the empty decade which would returnas Nan 
    /**
     * Returns a new, exact-sized Game[] of all games with globalSales >= minSales
     * AND criticScore >= minCriticScore.
     */
    public Game[] filterBlockbusters(double minSales, double minCriticScore) {
        int matchCount = 0;
        for (int i = 0; i < games.length; i++) {
            if (games[i].getGlobalSales() >= minSales
                    && games[i].getCriticScore() >= minCriticScore) {
                matchCount++;
            }
        }
        Game[] results = new Game[matchCount];
        int resultIndex = 0;
        for (int i = 0; i < games.length; i++) {
            if (games[i].getGlobalSales() >= minSales
                    && games[i].getCriticScore() >= minCriticScore) {
                results[resultIndex] = games[i];
                resultIndex++;
            }
        }
        return results;
    }

    /**
     * Returns the publisher name with the highest average critic score across all their games.
     */
    public String findMostConsistentPublisher() {
        // TODO: Implement using nested loops over the 1D games array
        return "";
    }

    // TODO: Add your Team Choice analytical method here!
}