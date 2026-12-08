package bo.gob.naabol.ifis.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.UUID;

@Entity
@Table(name = "categoria_subs")
@Data
public class CategoriaSubs {
    @Id
    private UUID id;

    private String idCategoria;
    private String codigo;
    private Integer codigoNumber;
    private String nombreSubcategoria;
    private String estado;
}
