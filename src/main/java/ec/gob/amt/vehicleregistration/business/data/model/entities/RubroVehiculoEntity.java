package ec.gob.amt.vehicleregistration.business.data.model.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "rubro_vehiculo")
public class RubroVehiculoEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rubro")
    private Integer idRubro;
    
    @ManyToOne
    @JoinColumn(name = "placa", referencedColumnName = "placa")
    private VehiculoEntity vehiculo;
    
    @Column(name = "rubro", length = 50)
    private String rubro;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo")
    private TipoRubro tipo;
    
    @Column(name = "valor", precision = 10, scale = 2)
    private BigDecimal valor;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoRubro estado;
    
    public enum TipoRubro {
        MULTA, IMPUESTO, INFRACCION
    }
    
    public enum EstadoRubro {
        PAGADO, PENDIENTE
    }
}