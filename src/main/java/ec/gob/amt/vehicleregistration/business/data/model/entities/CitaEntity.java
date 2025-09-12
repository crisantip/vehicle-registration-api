package ec.gob.amt.vehicleregistration.business.data.model.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
@Table(name = "cita")
public class CitaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cita")
    private Integer idCita;
    
    @ManyToOne
    @JoinColumn(name = "cedula", referencedColumnName = "cedula")
    private PropietarioEntity propietario;
    
    @ManyToOne
    @JoinColumn(name = "placa", referencedColumnName = "placa")
    private VehiculoEntity vehiculo;
    
    @Column(name = "fecha")
    private LocalDate fecha;
    
    @Column(name = "hora")
    private LocalTime hora;
}