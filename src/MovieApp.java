import java.util.*;
import java.util.stream.*;

public class MovieApp {

    // defining a record for our movie data
    record Movie(String title, String director, int year, double rating) {}

    public static void main(String[] args) {

        var movies = List.of(
                new Movie("Inception", "Christopher Nolan", 2010, 8.8),
                new Movie("The Matrix", "Lana Wachowski", 1999, 8.7),
                new Movie("Interstellar", "Christopher Nolan", 2014, 8.6),
                new Movie("The Godfather", "Francis Ford Coppola", 1972, 9.2),
                new Movie("Parasite", "Bong Joon-ho", 2019, 8.6),
                new Movie("Tenet", "Christopher Nolan", 2020, 7.4),
                new Movie("The Dark Knight", "Christopher Nolan", 2008, 9.0),
                new Movie("Pulp Fiction", "Quentin Tarantino", 1994, 8.9),
                new Movie("Fight Club", "David Fincher", 1999, 8.8),
                new Movie("The Shawshank Redemption", "Frank Darabont", 1994, 9.3),
                new Movie("The Social Network", "David Fincher", 2010, 7.7),
                new Movie("Django Unchained", "Quentin Tarantino", 2012, 8.4),
                new Movie("The Prestige", "Christopher Nolan", 2006, 8.5),
                new Movie("The Irishman", "Martin Scorsese", 2019, 7.8),
                new Movie("1917", "Sam Mendes", 2019, 8.3),
                new Movie("Blade Runner 2049", "Denis Villeneuve", 2017, 8.0),
                new Movie("Arrival", "Denis Villeneuve", 2016, 7.9),
                new Movie("The Hateful Eight", "Quentin Tarantino", 2015, 7.8),
                new Movie("Joker", "Todd Phillips", 2019, 8.4),
                new Movie("Oppenheimer", "Christopher Nolan", 2023, 8.6)
        );

        // task 1 - Filter all movies directed by Christopher Nolan and print their titles.
        System.out.println("Movies directed by Christopher Nolan:");
        movies.stream()
                .filter(m -> m.director().equals("Christopher Nolan"))
                .map(Movie::title)
                .forEach(System.out::println);

        // task 2 - Create a list of movies released after the year 2010, sorted by rating descending.
        System.out.println("\nMovies released after 2010 (sorted by rating):");
        movies.stream()
                .filter(m -> m.year() > 2010)
                .sorted(Comparator.comparing(Movie::rating).reversed())
                .forEach(m -> System.out.println(m.title() + " (" + m.rating() + ")"));

        // task 3.1 - Find the highest-rated movie in the year 2019 (use Optional). Print the movie details or a message like "No movies found for that year"
        System.out.println("\nHighest-rated movie in 2019:");
        Optional<Movie> best2019 = movies.stream()
                .filter(m -> m.year() == 2019)
                .max(Comparator.comparing(Movie::rating));

        best2019.ifPresentOrElse(
                m -> System.out.println(m.title() + " - " + m.rating()),
                () -> System.out.println("No movies found for that year")
        );

        // task 3.2 - Do the same for the year 2011
        System.out.println("\nHighest-rated movie in 2011:");
        Optional<Movie> best2011 = movies.stream()
                .filter(m -> m.year() == 2011)
                .max(Comparator.comparing(Movie::rating));

        best2011.ifPresentOrElse(
                m -> System.out.println(m.title() + " - " + m.rating()),
                () -> System.out.println("No movies found for that year")
        );


        // bonus 1 - Group the movies by director and print how many movies each has in the list.
        System.out.println("\nNumber of movies by each director:");
        movies.stream()
                .collect(Collectors.groupingBy(Movie::director, Collectors.counting()))
                .forEach((director, count) -> System.out.println(director + ": " + count));

        // bonus 2 - Calculate the average rating of all movies.
        System.out.println("\nAverage rating of all movies:");
        double averageRating = movies.stream()
                .collect(Collectors.averagingDouble(Movie::rating));
        System.out.printf("%.2f%n", averageRating);
    }
}
