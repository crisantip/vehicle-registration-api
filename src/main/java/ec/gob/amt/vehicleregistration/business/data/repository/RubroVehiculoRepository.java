package ec.gob.amt.vehicleregistration.business.data.repository;

import ec.gob.amt.vehicleregistration.business.data.model.entities.RubroVehiculoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RubroVehiculoRepository extends JpaRepository<RubroVehiculoEntity, Integer> {
    
    @Query("SELECT r FROM RubroVehiculoEntity r WHERE r.vehiculo.placa = :placa")
    List<RubroVehiculoEntity> findByPlaca(@Param("placa") String placa);
    
    @Query("SELECT r FROM RubroVehiculoEntity r WHERE r.vehiculo.placa = :placa AND r.tipo = :tipo")
    List<RubroVehiculoEntity> findByPlacaAndTipo(@Param("placa") String placa, @Param("tipo") RubroVehiculoEntity.TipoRubro tipo);
    
    @Query("SELECT r FROM RubroVehiculoEntity r WHERE r.vehiculo.placa = :placa AND r.estado = :estado")
    List<RubroVehiculoEntity> findByPlacaAndEstado(@Param("placa") String placa, @Param("estado") RubroVehiculoEntity.EstadoRubro estado);
    
    @Query("SELECT r FROM RubroVehiculoEntity r WHERE r.vehiculo.placa = :placa AND r.tipo = :tipo AND r.estado = :estado")
    List<RubroVehiculoEntity> findByPlacaAndTipoAndEstado(@Param("placa") String placa, @Param("tipo") RubroVehiculoEntity.TipoRubro tipo, @Param("estado") RubroVehiculoEntity.EstadoRubro estado);
}