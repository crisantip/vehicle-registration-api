package com.amt.matriculacion.negocio.dominio.mapeador;

import com.amt.matriculacion.model.RubroVehiculo;
import com.amt.matriculacion.negocio.data.model.entities.RubroVehiculoEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RubroVehiculoMapper {
    
    RubroVehiculo toModel(RubroVehiculoEntity entity);
}