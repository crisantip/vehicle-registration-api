package com.amt.matriculacion.negocio.data.model.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "propietario")
public class PropietarioEntity {
    
    @Id
    @Column(name = "cedula", length = 10)
    private String cedula;
    
    @Column(name = "nombres", length = 50)
    private String nombres;
    
    @Column(name = "apellidos", length = 50)
    private String apellidos;
}