package Version1;

import Version1.Entity.*;
import Version1.Repository.*;
import Version1.exceptions.countryNotFoundException;
import Version1.exceptions.genreNotFoundException;
import Version1.exceptions.movieNotFoundException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataLoader {
    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);
    


    @Bean
    CommandLineRunner initDatabase(
            UserRepository userRepo,
            CountryRepository countryRepo,
            GenreRepository genreRepo,
            MovieRepository movieRepo,
            RatingRepository ratingRepo,
            CommentRepository commentRepo
    ) {
        return args -> {
            log.info("Data load start");
            try {
//            ratingRepo.deleteAll();
//            movieRepo.deleteAll();
//            genreRepo.deleteAll();
//            countryRepo.deleteAll();
//            userRepo.deleteAll();
//            commentRepo.deleteAll();

                if (userRepo.count() == 0) {
                    log.info("users load start");
                    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
                    userRepo.saveAll(List.of(



                            new User(1, "Admin", "admin1@gmail.com", encoder.encode("pass1"),"admin"),
                            new User(2, "Watcher", "admin2@gmail.com", "pass2","admin"),
                            new User(3, "Observer", "observer@gmail.com", "pass3","admin"),
                            new User(4, "Alex", "alex@gmail.com", "pass4","admin")

                    ));
                    log.info("users added");
                }

                if (countryRepo.count() == 0) {
                    log.info("countries load start");
                    Country usa = new Country("USA");
                    Country uk = new Country("UK");
                    Country france = new Country("France");
                    Country germany = new Country("Germany");
                    Country newzealand = new Country("New Zealand");

                    countryRepo.saveAll(List.of(usa, uk, france,germany,newzealand));
                    log.info("countries added");
                }

                    if (genreRepo.count() == 0) {
                        log.info("genres load start");
                        Genre historical = new Genre("Historical");
                        Genre war = new Genre("War");
                        Genre biography = new Genre("Biography");
                        Genre adventure = new Genre("Adventure");
                        Genre scifi = new Genre("Sci‑Fi");
                        Genre comedy = new Genre("Comedy");
                        Genre animation = new Genre("Animation");
                        Genre drama = new Genre("Drama");
                        Genre action = new Genre("Action");
                        Genre romance = new Genre("Romance");
                        Genre crime = new Genre("Crime");
                        Genre thriller = new Genre("Thriller");
                        Genre fantasy = new Genre("Fantasy");
                        genreRepo.saveAll(List.of( drama, war, animation, biography, adventure, crime, thriller, fantasy, romance, action, historical, comedy, scifi));
                        log.info("genres added");
                    }

                    if (movieRepo.count() == 0) {
                        Country newzealand = countryRepo.findByName("New Zealand")
                                .orElseThrow(() -> new countryNotFoundException("New Zealand not found"));
                        Country germany = countryRepo.findByName("Germany")
                                .orElseThrow(() -> new countryNotFoundException("Germany not found"));
                        Country usa = countryRepo.findByName("USA")
                                .orElseThrow(() -> new countryNotFoundException("USA not found"));
                        Country uk = countryRepo.findByName("UK")
                                .orElseThrow(() -> new countryNotFoundException("UK not found"));
                        Country france = countryRepo.findByName("France")
                                .orElseThrow(() -> new countryNotFoundException("France not found"));
                        Genre comedy = genreRepo.findByName("Comedy").orElseThrow(() -> new genreNotFoundException("Comedy not found"));
                        Genre adventure = genreRepo.findByName("Adventure")
                                .orElseThrow(() -> new genreNotFoundException("Adventure not found"));
                        Genre biography = genreRepo.findByName("Biography")
                                .orElseThrow(() -> new genreNotFoundException("Biography not found"));
                        Genre drama = genreRepo.findByName("Drama")
                                .orElseThrow(() -> new genreNotFoundException("Drama not found"));
                        Genre war = genreRepo.findByName("War")
                                .orElseThrow(() -> new genreNotFoundException("War not found"));
                        Genre scifi = genreRepo.findByName("Sci‑Fi")
                               .orElseThrow(() -> new genreNotFoundException("Sci‑Fi not found"));
                        Genre crime = genreRepo.findByName("Crime")
                                .orElseThrow(() -> new genreNotFoundException("Crime not found"));
                        Genre fantasy = genreRepo.findByName("Fantasy")
                                .orElseThrow(() -> new genreNotFoundException("Fantasy not found"));
                        Genre animation = genreRepo.findByName("Animation")
                                .orElseThrow(() -> new genreNotFoundException("Animation not found"));
                        Genre action = genreRepo.findByName("Action")
                                .orElseThrow(() -> new genreNotFoundException("Action not found"));

                        Genre fanhistoricaltasy = genreRepo.findByName("Historical")
                                .orElseThrow(() -> new genreNotFoundException("Historical not found"));

                        Movie movie = new Movie();
                        movie.setNameRUS("Побег из Шоушенка");
                        movie.setNameENG("The Shawshank Redemption");
                        movie.setYear(1994);
                        movie.setPrice(9.99);
                        movie.setDescription("История Энди Дюфрейна, осуждённого за убийство, которого он не совершал.");
//countries
                        movie.setCountries(List.of(usa, uk));
                        movie.setGenres(List.of(drama, crime));

//rating
                        Rating rating = new Rating();
                        rating.setMovie(movie);
                        rating.setIMDb(9.3);
                        rating.setCritics(91);
                        rating.setRate(95);
                        rating.setMovie(movie);
                        movie.setRating(rating);

                        movieRepo.save(movie);

                        ObjectMapper mapper = new ObjectMapper();
                        InputStream is = getClass().getResourceAsStream("/data/Films.json");
                        if (is == null) {
                            log.error("Cannot find /data/Films.json in classpath");
                            throw new IllegalStateException("File not found: Films.json");
                        }
                        JsonNode root = mapper.readTree(is);
                        for (JsonNode movieNode : root) {
                            log.info("JSON load start");
                            System.out.println("start reading");
                            Movie movie4 = new Movie();
                            movie4.setNameRUS(movieNode.get("nameRUS").asText());

                            movie4.setNameENG(movieNode.get("nameENG").asText());
                            log.info("JSON load "+movieNode.get("nameENG").asText());
                            movie4.setYear(movieNode.get("year").asInt());
                            movie4.setPrice(movieNode.get("price").asDouble());
                            movie4.setDescription(movieNode.get("description").asText());

                            System.out.println(movie4.toString());
                            // --- Countries ---
                            List<Country> countries4 = new ArrayList<>();
                            for (JsonNode c : movieNode.get("countries")) {
                                String countryName4 = c.asText();
                                log.info("JSON load genres "+movieNode.get("nameENG").asText());
                                Country country4 = countryRepo.findByName(countryName4).orElseThrow(() -> new RuntimeException("Country not found: " + countryName4));
                                ;

                                // Country country4 = countryRepo.findByName(countryName4)
                                //   .orElseGet(() -> countryRepo.save(new Country(countryName4)));
                                countries4.add(country4);
                            }
                            movie4.setCountries(countries4);

                            // --- Genres ---
                            List<Genre> genres4 = new ArrayList<>();
                            for (JsonNode g : movieNode.get("genres")) {
                                String genreName = g.asText();
                                ;
                                Genre genre4 = genreRepo.findByName(genreName).orElseThrow(() -> new RuntimeException("genre not found: " + genres4));
                                //  .orElseGet(() -> genreRepo.save(new Genre(genreName)));
                                log.info("JSON load genres "+genre4);
                                genres4.add(genre4);
                            }
                            movie4.setGenres(genres4);
                            // --- Rating ---
                            JsonNode ratingNode = movieNode.get("rating");
                            Rating rating4 = new Rating();
                            rating4.setIMDb(ratingNode.get("imdb").asDouble());
                            rating4.setCritics(ratingNode.get("critics").asInt());
                            rating4.setRate(ratingNode.get("rate").asDouble());
                            rating4.setMovie(movie4);
                            movie4.setRating(rating4);
                            System.out.println(movie4.toString());
                            movieRepo.save(movie4);


//                    //movie 2
//                    Movie movie2 = new Movie();
//                    movie2.setNameRUS("Зелёная миля");
//                    movie2.setNameENG("The Green Mile");
//                    movie2.setYear(1999);
//                    movie2.setPrice(8.99);
//                    movie2.setDescription("Пол Эджкомб не верил в чудеса, пока не столкнулся с заключённым Джоном Коффи, обладающим даром исцеления.");
//                    movie2.setCountries(List.of(usa));
//                    movie2.setGenres(List.of(drama, fantasy));
//                    Rating rating2 = new Rating();
//                    rating2.setIMDb(8.6);
//                    rating2.setCritics(82);
//                    rating2.setRate(93);
//                    rating2.setMovie(movie2);
//                    movie2.setRating(rating2);
//                    movieRepo.save(movie2);
//                    System.out.println("vefore reading");
//                    //movie From JSON
//                }
//                else {
//
//
//                    for (JsonNode movieNode : root) {
//                        log.info("JSON load start");
//                        System.out.println("start reading");
//                        Movie movie4 = new Movie();
//                        movie4.setNameRUS(movieNode.get("nameRUS").asText());
//                        movie4.setNameENG(movieNode.get("nameENG").asText());
//                        movie4.setYear(movieNode.get("year").asInt());
//                        movie4.setPrice(movieNode.get("price").asDouble());
//                        movie4.setDescription(movieNode.get("description").asText());
//
//                        System.out.println(movie4.toString());
//                        // --- Countries ---
//                        List<Country> countries4 = new java.util.ArrayList<>();
//                        for (JsonNode c : movieNode.get("countries")) {
//                            String countryName4 = c.asText();
//                            Country country4 = countryRepo.findByName(countryName4)
//                                    .orElseGet(() -> countryRepo.save(new Country(countryName4)));
//                            countries4.add(country4);
//                        }
//                        movie4.setCountries(countries4);
//
//                        // --- Genres ---
//                        List<Genre> genres4 = new java.util.ArrayList<>();
//                        for (JsonNode g : movieNode.get("genres")) {
//                            String genreName = g.asText();
//                            Genre genre4 = genreRepo.findByName(genreName)
//                                    .orElseGet(() -> genreRepo.save(new Genre(genreName)));
//                            genres4.add(genre4);
//                        }
//                        movie4.setGenres(genres4);
//                        // --- Rating ---
//                        JsonNode ratingNode = movieNode.get("rating");
//                        Rating rating4 = new Rating();
//                        rating4.setIMDb(ratingNode.get("imdb").asDouble());
//                        rating4.setCritics(ratingNode.get("critics").asInt());
//                        rating4.setRate(ratingNode.get("rate").asDouble());
//                        rating4.setMovie(movie4);
//                        movie4.setRating(rating4);
//                        System.out.println(movie4.toString());
//                        movieRepo.save(movie4);
//                    }
                            //}

//            User user1 = userRepo.getReferenceById(1L);
//
//            Comment comment = new Comment();
//            comment.setMovie(movie);
//            comment.setUser(user1);
//            comment.setMovie(movie);
//            comment.setUser(user1);
//            comment.setDescription("Один из лучших фильмов всех времён!");
//            comment.setRate(10);
//
//            commentRepo.save(comment);
                        }
                    }

                log.info("Data loaded succesful");
                System.out.println("data loaded successfully");
            } catch (Exception e) {
                log.error("error in Data load", e);
            }
        };
    }
}
