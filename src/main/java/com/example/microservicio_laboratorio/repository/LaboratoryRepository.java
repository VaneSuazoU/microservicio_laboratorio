package com.example.microservicio_laboratorio.repository;

import com.example.microservicio_laboratorio.model.Laboratory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaboratoryRepository extends JpaRepository<Laboratory, Long> {}
