package bo.gob.naabol.ifis.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "vm_1_inventario_ordenado_codigo_activo")
@Data
public class InventarioOrdenado {

    @Id
    private UUID id;

    private String crCodigo;
    private String crDetalle;
    private BigDecimal precioUnitario;
    private String nombreCategoria;
    private String nombreSubcategoria;
    private String ofNombre;
    private String peNombre;
    private String fechaCorte;
    private String fechaAlta;
    private Integer anoVidaUtil;
    private BigDecimal coeficiente;
    private BigDecimal depreciacionAcumulada;
    private BigDecimal valorNeto;
}
