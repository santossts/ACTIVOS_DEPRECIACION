package bo.gob.naabol.ifis.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "vm_resumen_grupo_contable")
@Data
public class ResumenGrupoContable {
    @Id
    @Column(name = "nombre_categoria")
    private String nombreCategoria;

    @Column(name = "cantidad")
    private Long cantidad;

    @Column(name = "ano_vida_util")
    private Integer anoVidaUtil;

    @Column(name = "precio_unitario")
    private BigDecimal precioUnitario;

    @Column(name = "depreciacion_acumulada")
    private BigDecimal depreciacionAcumulada;

    @Column(name = "valor_neto")
    private BigDecimal valorNeto;
}
