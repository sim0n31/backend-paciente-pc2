package com.upc.corsapi.controller;

import com.upc.corsapi.model.Mina;
import com.upc.corsapi.repository.MinaRespository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/minas")
@CrossOrigin(origins = {"http://localhost:9876", "http://localhost:4200"}) // Habilita CORS para el puerto Angular
public class MinaController {
    final MinaRespository minaRepository;

    public MinaController(MinaRespository minaRepository) {
        this.minaRepository = minaRepository;
     }
    @GetMapping
    public List<Mina> getMinas() {
        return minaRepository.findAll();
    }

    @PostMapping()
    public Mina addMina(@RequestBody Mina mina) {
        return minaRepository.save(mina);
    }
}
