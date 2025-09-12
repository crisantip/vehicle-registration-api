package com.amt.matriculacion.negocio.dominio.servicio.impl;

import java.util.List;

import com.amt.matriculacion.negocio.data.model.entities.RubroVehiculoEntity;
import com.amt.matriculacion.negocio.data.repository.RubroVehiculoRepository;
import com.amt.matriculacion.negocio.dominio.mapeador.RubroVehiculoMapper;
import com.amt.matriculacion.negocio.dominio.servicio.RubroServicio;
import com.amt.matriculacion.model.RubroVehiculo;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class RubroServicioImpl implements RubroServicio {

    private final RubroVehiculoRepository repository;
    private final RubroVehiculoMapper mapper;

    @Override
    public List<RubroVehiculo> obtenerRubros(String placa, String tipo, String estado) {
        List<RubroVehiculoEntity> entities;
        
        if (tipo != null && estado != null) {
            entities = repository.findByPlacaAndTipoAndEstado(placa, 
                RubroVehiculoEntity.TipoRubro.valueOf(tipo), 
                RubroVehiculoEntity.EstadoRubro.valueOf(estado));
        } else if (tipo != null) {
            entities = repository.findByPlacaAndTipo(placa, 
                RubroVehiculoEntity.TipoRubro.valueOf(tipo));
        } else if (estado != null) {
            entities = repository.findByPlacaAndEstado(placa, 
                RubroVehiculoEntity.EstadoRubro.valueOf(estado));
        } else {
            entities = repository.findByPlaca(placa);
        }
        
        return entities.stream()
                .map(mapper::toModel)
                .toList();
    }
}
