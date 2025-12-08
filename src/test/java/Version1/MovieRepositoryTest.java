package Version1;

import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import Version1.Entity.Country;
import Version1.Entity.Genre;
import Version1.Entity.Movie;
import Version1.Repository.CountryRepository;
import Version1.Repository.GenreRepository;
import Version1.Repository.MovieRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;


@DataJpaTest
@EntityScan("Version1.Entity")
@EnableJpaRepositories("Version1.Repository")
class MovieRepositoryTest {

    @Autowired
    private MovieRepository movieRepo;

    @Autowired
    private GenreRepository genreRepo;

    @Autowired
    private CountryRepository countryRepo;



    @Test
    void testAddAndDeleteMovieInSameTest() {


        Country usa = countryRepo.save(new Country("USA"));
        Genre crime = genreRepo.save(new Genre("Crime"));


        Movie movie = new Movie();
        movie.setNameRUS("Кровавый четверг");
        movie.setNameENG("Thursday");
        movie.setYear(1998);
        movie.setPrice(5.99);
        movie.setDescription("Криминальный боевик в стиле Тарантино.");
        movie.setCountries(List.of(usa));
        movie.setGenres(List.of(crime));


        Movie saved = movieRepo.save(movie);

        assertThat(saved.getMovieID()).isGreaterThan(0);

        int id = saved.getMovieID();


        Optional<Movie> found = movieRepo.findById((long) id);
        assertThat(found).isPresent();


        movieRepo.deleteById((long) id);


        Optional<Movie> deleted = movieRepo.findById((long) id);
        assertThat(deleted).isNotPresent();
    }
}
