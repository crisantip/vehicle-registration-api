package com.amt.matriculacion.negocio.dominio.servicio.impl;

import java.math.BigDecimal;
import java.util.List;

import com.amt.matriculacion.negocio.dominio.servicio.RubroServicio;
import com.amt.matriculacion.model.RubroVehiculo;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@AllArgsConstructor
public class RubroServicioImpl implements RubroServicio {

    @Override
    public List<RubroVehiculo> obtenerRubros(String placa, String tipo, String estado) {
        var rubros = List.of(
                new RubroVehiculo()
                        .nombre("SRI")
                        .tipo("impuesto")
                        .valor(new BigDecimal(500))
                        .estado("PENDIENTE"),
                new RubroVehiculo()
                        .nombre("FONDO VIAL")
                        .tipo("impuesto")
                        .valor(new BigDecimal(500))
                        .estado("PAGADO")
        );
        
        return rubros.stream()
                .filter(rubro -> tipo == null || tipo.equals(rubro.getTipo()))
                .filter(rubro -> estado == null || estado.equals(rubro.getEstado()))
                .toList();
    }
}
