package com.fca.cafeteria.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Accede a los datos
public interface BebidaRepository extends JpaRepository<Bebida, Integer> {
    // Heredamos los metodos de Spring Data JPA (CRUD)
    // <Alumno, Interger>
}