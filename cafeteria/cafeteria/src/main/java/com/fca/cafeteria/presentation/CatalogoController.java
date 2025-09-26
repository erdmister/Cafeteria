package com.fca.cafeteria.presentation;

import com.fca.cafeteria.data.Bebida;
import com.fca.cafeteria.data.TipoBebida;
import com.fca.cafeteria.domain.CatalogoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/catalogo")
public class CatalogoController {

    private final CatalogoService catalogoService;

    public CatalogoController(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    @PostMapping("/bebida")
    public Bebida registrarBebida(@RequestBody BebidaRequest request) {
        Bebida bebida = request.getBebida();
        TipoBebida tipo = request.getTipoBebida();
        return catalogoService.registrarBebida(bebida, tipo);
    }

    // DTO interno para recibir los dos objetos en un solo JSON
    public static class BebidaRequest {
        private Bebida bebida;
        private TipoBebida tipoBebida;

        public Bebida getBebida() { return bebida; }
        public void setBebida(Bebida bebida) { this.bebida = bebida; }

        public TipoBebida getTipoBebida() { return tipoBebida; }
        public void setTipoBebida(TipoBebida tipoBebida) { this.tipoBebida = tipoBebida; }
    }
}
