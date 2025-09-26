package com.fca.cafeteria.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BebidaIngredienteRepository extends JpaRepository<BebidaIngrediente, Integer> {
    // Genera automaticamento los metodos de CRUD (sava, findByID, findAll, etc)
}
