package ec.gob.amt.vehicleregistration.business.domain.service.impl;

import java.util.List;

import ec.gob.amt.vehicleregistration.business.data.model.entities.RubroVehiculoEntity;
import ec.gob.amt.vehicleregistration.business.domain.exception.BusinessException;
import ec.gob.amt.vehicleregistration.business.data.repository.RubroVehiculoRepository;
import ec.gob.amt.vehicleregistration.business.domain.mapper.RubroVehiculoMapper;
import ec.gob.amt.vehicleregistration.business.domain.service.RubroServicio;
import org.springframework.stereotype.Service;

import ec.gob.amt.vehicleregistration.model.RubroVehiculo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class RubroServicioImpl implements RubroServicio {

    private final RubroVehiculoRepository repository;
    private final RubroVehiculoMapper mapper;

    @Override
    public List<RubroVehiculo> getRubros(String placa, String tipo, String estado) {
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
    
    @Override
    public void validarRubrosPendientes(String placa) {
        var rubrosPendientes = getRubros(placa, null, "PENDIENTE");
        if (!rubrosPendientes.isEmpty()) {
            throw new BusinessException(String.format("El vehículo con placa %s tiene rubros pendientes de pago", placa));
        }
    }
}
