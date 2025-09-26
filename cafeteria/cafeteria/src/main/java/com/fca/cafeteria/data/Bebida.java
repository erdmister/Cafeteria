package com.fca.cafeteria.data;

import jakarta.persistence.*;
import lombok.Data;

@Entity // Indica que esto es una tabla BD
@Table(name = "tBebida") //nombre de la tabla
@Data // Implementa los metodos get, set, etc...
public class Bebida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idBebida;

    private String nombre;
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "idTipoBebida") // Para señalar que va a ser una llave foranea
    private TipoBebida tipoBebida;
}