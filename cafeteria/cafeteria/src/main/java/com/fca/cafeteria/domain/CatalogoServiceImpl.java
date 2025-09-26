package com.fca.cafeteria.domain;

import com.fca.cafeteria.data.Bebida;
import com.fca.cafeteria.data.TipoBebida;
import com.fca.cafeteria.data.BebidaRepository;
import com.fca.cafeteria.data.TipoBebidaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CatalogoServiceImpl implements CatalogoService {

    private final BebidaRepository bebidaRepository;
    private final TipoBebidaRepository tipoBebidaRepository;

    public CatalogoServiceImpl(BebidaRepository bebidaRepository,
                               TipoBebidaRepository tipoBebidaRepository) {
        this.bebidaRepository = bebidaRepository;
        this.tipoBebidaRepository = tipoBebidaRepository;
    }

    @Override
    @Transactional
    public Bebida registrarBebida(Bebida bebida, TipoBebida tipoBebida) {
        // 1. Verificar si ya existe el tipo de bebida
        TipoBebida tipoExistente = tipoBebidaRepository
                .findById(tipoBebida.getIdTipoBebida())
                .orElseGet(() -> tipoBebidaRepository.save(tipoBebida));

        // 2. Asignar el tipo de bebida a la bebida
        bebida.setTipoBebida(tipoExistente);

        // 3. Verificar si la bebida ya existe
        return bebidaRepository.save(bebida);
    }
}
