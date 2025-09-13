package ec.gob.amt.vehicleregistration.security.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "seg_authority")
@Data
public class AuthorityEntity{

    @Id
    @Column(name = "authority_id")
    private Long id = 0L;

    @Column(name = "name")
    private String name = "";

}