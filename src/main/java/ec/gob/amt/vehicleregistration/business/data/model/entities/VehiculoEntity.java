package ec.gob.amt.vehicleregistration.business.data.model.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "vehiculo")
public class VehiculoEntity {
    
    @Id
    @Column(name = "placa", length = 10)
    private String placa;
    
    @Column(name = "marca", length = 30)
    private String marca;
    
    @Column(name = "modelo", length = 30)
    private String modelo;
    
    @Column(name = "anio")
    private Integer anio;
    
    @ManyToOne
    @JoinColumn(name = "cedula", referencedColumnName = "cedula")
    private PropietarioEntity propietario;
}