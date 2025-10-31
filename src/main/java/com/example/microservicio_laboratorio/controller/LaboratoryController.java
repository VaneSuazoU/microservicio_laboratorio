package com.example.microservicio_laboratorio.controller;

import com.example.microservicio_laboratorio.model.Laboratory;
import com.example.microservicio_laboratorio.repository.LaboratoryRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/labs")
public class LaboratoryController {

  private final LaboratoryRepository repo;
  public LaboratoryController(LaboratoryRepository repo){ this.repo = repo; }

  // Listar todos
  @GetMapping
  public List<Laboratory> all(){ return repo.findAll(); }

  // Obtener por id
  @GetMapping("/{id}")
  public ResponseEntity<Laboratory> byId(@PathVariable Long id){
    return repo.findById(id).map(ResponseEntity::ok)
      .orElse(ResponseEntity.notFound().build());
  }

  // Crear
  @PostMapping
  public Laboratory create(@RequestBody Laboratory l){ return repo.save(l); }

  // Actualizar
  @PutMapping("/{id}")
  public ResponseEntity<Laboratory> update(@PathVariable Long id, @RequestBody Laboratory l){
    return repo.findById(id).map(db -> {
      db.setName(l.getName());
      db.setAddress(l.getAddress());
      return ResponseEntity.ok(repo.save(db));
    }).orElse(ResponseEntity.notFound().build());
  }

  // Eliminar
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id){
    if(!repo.existsById(id)) return ResponseEntity.notFound().build();
    repo.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}