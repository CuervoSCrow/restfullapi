package crow.example.restfullapi.service;

import crow.example.restfullapi.entity.Local;
import crow.example.restfullapi.error.LocalNotFoundException;

import java.util.List;
import java.util.Optional;

public interface LocalService {

    List<Local> findAllLocals();
    Local saveLocal(Local local);
    Local updateLocal(Long id, Local local);
    void deleteLocal(Long id);
    Optional<Local> findLocalByNameWithJPQL(String name);
    Optional<Local> findByName(String name);
    Optional<Local> findByNameIgnoreCase(String name);
    List<Local> findByNameIgnoreCaseContaining(String name);
    Local findById(Long id) throws LocalNotFoundException;
}
