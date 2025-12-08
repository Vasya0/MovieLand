package Version1;

import Version1.Entity.Genre;
import Version1.Repository.GenreRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class GenreRepositoryTest {

    @Autowired
    private GenreRepository genreRepository;

    @Test
    void testAddAndDeleteGenre() {


        Genre genre = new Genre("Horror");
        Genre saved = genreRepository.save(genre);

        assertThat(saved.getId()).isNotNull();


        genreRepository.delete(saved);

        boolean exists = genreRepository.findById(saved.getId()).isPresent();
        assertThat(exists).isFalse();
    }
}
