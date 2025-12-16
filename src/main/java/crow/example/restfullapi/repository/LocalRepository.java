package crow.example.restfullapi.repository;

import crow.example.restfullapi.entity.Local;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocalRepository
    extends JpaRepository<Local,Long> {


}
