package com.amt.matriculacion.negocio.dominio.servicio;

import java.util.List;

import com.amt.matriculacion.model.RubroVehiculo;

public interface RubroServicio {

    List<RubroVehiculo> obtenerRubros(String placa, String tipo, String estado);
}
