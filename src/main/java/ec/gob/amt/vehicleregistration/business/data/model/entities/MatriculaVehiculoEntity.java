package ec.gob.amt.vehicleregistration.business.data.model.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "matricula_vehiculo")
public class MatriculaVehiculoEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_matricula")
    private Integer idMatricula;
    
    @ManyToOne
    @JoinColumn(name = "placa", referencedColumnName = "placa")
    private VehiculoEntity vehiculo;
    
    @Column(name = "anio")
    private Integer anio;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoMatricula estado;
    
    public enum EstadoMatricula {
        REVISION_DOCUMENTOS,
        RECHAZADO_RTV,
        APROBADO_RTV,
        MATRICULADO
    }
}