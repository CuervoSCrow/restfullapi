package crow.example.restfullapi.repository;

import crow.example.restfullapi.entity.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LocalRepository
    extends JpaRepository<Local,Long> {

//    Consultas con JPQL
    @Query("SELECT l FROM Local l WHERE l.name = :name")
    Optional<Local> findLocalByNameWithJPQL(String name);

//    Consultas con Inversion de Control

    Optional<Local> findByName(String name);

    Optional<Local> findByNameIgnoreCase(String name);

    List<Local> findByNameIgnoreCaseContaining(String name);


}
