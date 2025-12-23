package crow.example.restfullapi.repository;

import crow.example.restfullapi.entity.Local;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class LocalRepositoryTest {

    @Autowired
    private LocalRepository localRepository;

    @Autowired
    TestEntityManager testEntityManager;

    @BeforeEach
    void setUp() {
        Local local =
                Local.builder()
                        .name("Supermarket")
                        .floor("Third Floor")
                        .code("123-456")
                        .build();
        testEntityManager.persist(local);
    }

    @Test
    public void findLocalByNameIgnoreCaseFoundTest(){
        Optional<Local> localOptional =
                localRepository.findByNameIgnoreCase("supermarket");
        assertEquals(localOptional.get().getName(),"Supermarket");
        System.out.println("localOptional.get() = " +
                localOptional.get());
    }

    @Test
    public void findLocalByNameIgnoreCaseNotFoundTest(){
        Optional<Local> localOptional =
                localRepository.findByNameIgnoreCase("Pharmacy");
        assertEquals(localOptional,Optional.empty());
        System.out.println("localOptional.isPresent() = " +
                localOptional.isPresent());
    }
}