package crow.example.restfullapi.controllers;

import crow.example.restfullapi.entity.Local;
import crow.example.restfullapi.error.LocalNotFoundException;
import crow.example.restfullapi.service.LocalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class LocalController {

    @Autowired
    LocalService localService;

    @GetMapping("/findAllLocals")
    public List<Local> findAllLocals() {
        return localService.findAllLocals();
    }

    @PostMapping("/saveLocal")
    public Local saveLocal(
            @Valid
            @RequestBody Local local) {
        return localService.saveLocal(local);
    }

    @PutMapping("/updateLocal/{id}")
    public Local updateLocal(
            @PathVariable Long id,
            @RequestBody Local local) {
        return localService.updateLocal(id,local);
    }

    @DeleteMapping("/deleteLocal/{id}")
    public String deleteLocal(@PathVariable Long id) {
        localService.deleteLocal(id);
        return "Local deleted with id : " + id;
    }

    @GetMapping("/findLocalByNameWithJPQL/{name}")
    public Local findLocalByNameWithJPQL(
            @PathVariable String name) {
        return localService
                .findLocalByNameWithJPQL(name)
                .orElse(null);
    }

    @GetMapping("/findByName/{name}")
    public Optional<Local> findByName(
            @PathVariable String name) {
        return localService
                .findByName(name);

    }

    @GetMapping("/findByNameIgnoreCase/{name}")
    public Optional<Local> findByNameIgnoreCase(
            @PathVariable String name) {
        return localService
                .findByNameIgnoreCase(name);
    }

    @GetMapping("/findbByNameIgnoreCaseContaining/{name}")
    public List<Local> findbByNameIgnoreCaseContaining(
            @PathVariable String name) {
        return localService
                .findByNameIgnoreCaseContaining(name);
    }

    @GetMapping("/findLocalById/{id}")
    public Local findLocalById(
            @PathVariable Long id)
        throws LocalNotFoundException {
        return localService.findById(id);
    }



}
