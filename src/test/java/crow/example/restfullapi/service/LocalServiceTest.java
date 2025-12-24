package crow.example.restfullapi.service;

import crow.example.restfullapi.entity.Local;
import crow.example.restfullapi.repository.LocalRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class LocalServiceTest {

    @Autowired
    private LocalService localService;

    @MockitoBean
    private LocalRepository localRepository;

    @BeforeEach
    void setUp() {
        Local local = Local.builder()
                .id(1L)
                .name("Petshop")
                .floor("1st Floor")
                .code("Pet-050-2")
                .build();
        Mockito.when(localRepository.findByNameIgnoreCase("Petshop"))
                .thenReturn(Optional.of(local));
    }

    @Test
    @DisplayName("Prueba de obtencion de informacion de un local enviando un nombre validoP")
    public void findByNameIgnoreCaseShouldFoundTest(){
        String name = "Petshop";
        Local localOpt = localService.findByNameIgnoreCase(name).get();
        assertEquals(name, localOpt.getName());
        System.out.println("Found local: " + localOpt);
    }
}