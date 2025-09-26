package com.fca.cafeteria.data;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "tIngrediente")
@Data
public class Ingrediente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idIngrediente;

    private String nombre;

    @OneToMany(mappedBy = "ingrediente")
    private List<BebidaIngrediente> bebidaIngredientes;

}