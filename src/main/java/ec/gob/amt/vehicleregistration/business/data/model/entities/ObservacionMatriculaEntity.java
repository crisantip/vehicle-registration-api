package ec.gob.amt.vehicleregistration.business.data.model.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "observacion_matricula")
public class ObservacionMatriculaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_observacion")
    private Integer idObservacion;
    
    @ManyToOne
    @JoinColumn(name = "id_matricula", referencedColumnName = "id_matricula")
    private MatriculaVehiculoEntity matricula;
    
    @Column(name = "observacion")
    private String observacion;
    
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
}