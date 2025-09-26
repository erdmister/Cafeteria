package com.fca.cafeteria.domain;

import com.fca.cafeteria.data.Bebida;
import com.fca.cafeteria.data.TipoBebida;

public interface CatalogoService {
    // Obliga ala clase a implementar este metodo
    Bebida registrarBebida(Bebida bebida, TipoBebida tipoBebida);
}