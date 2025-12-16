package crow.example.restfullapi.service;

import crow.example.restfullapi.entity.Local;

import java.util.List;

public interface LocalService {

    List<Local> findAllLocals();
}
