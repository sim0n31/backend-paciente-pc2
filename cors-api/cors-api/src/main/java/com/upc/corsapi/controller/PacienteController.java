package com.upc.corsapi.controller;

import com.upc.corsapi.model.Paciente;
import com.upc.corsapi.repository.PacienteRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = {"http://localhost:9876", "http://localhost:4200"}) // Habilita CORS para el puerto Angular
public class PacienteController {
    final PacienteRepository repository;

    public PacienteController(PacienteRepository repository) {
        this.repository = repository;
    }

    //Devuelve todos los registros de la tabla Paciente
    @GetMapping
    public List<Paciente> getPacientes() {
        return repository.findAll();
    }

    //Busca un paciente por su id
    @GetMapping("/{id}")
    public Paciente getPaciente(@PathVariable Long id) {
        return repository.getById(id);
    }


    //Guarda un nuevo paciente en la BD
    @PostMapping
    public Paciente addPaciente(@RequestBody Paciente paciente) {
        return repository.save(paciente);
    }

    //Actualiza el paciente que tenga ese ID.
    @PutMapping("/{id}")
    public Paciente updatePaciente(@PathVariable Long id, @RequestBody Paciente paciente) {
        paciente.setId(id);
        return repository.save(paciente);
    }

    //Borra un paciente por su ID
    @DeleteMapping("/{id}")
    public void deletePaciente(@PathVariable Long id) {
        repository.deleteById(id);
    }
}

