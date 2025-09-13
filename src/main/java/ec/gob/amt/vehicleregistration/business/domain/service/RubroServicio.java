package ec.gob.amt.vehicleregistration.business.domain.service;

import java.util.List;

import ec.gob.amt.vehicleregistration.model.RubroVehiculo;

public interface RubroServicio {

    List<RubroVehiculo> getRubros(String placa, String tipo, String estado);
    void validarRubrosPendientes(String placa);
}
