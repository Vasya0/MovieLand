package Version1;

import Version1.Entity.Country;
import Version1.Repository.CountryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CountryRepositoryTest {

    @Autowired
    private CountryRepository countryRepository;

    @Test
    void testAddAndDeleteCountry() {

        Country country = new Country("Japan");
        Country saved = countryRepository.save(country);


        assertThat(saved.getCountryID()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Japan");


        countryRepository.delete(saved);


        boolean exists = countryRepository.findById(saved.getCountryID()).isPresent();
        assertThat(exists).isFalse();
    }
}
