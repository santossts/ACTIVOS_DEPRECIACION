package bo.gob.naabol.ifis.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "vm_bajas_activos")
@Data
public class VmInventarioBajas {

    @Id
    @Column(name = "cr_codigo")
    private String crCodigo;
    @Column(name = "cr_detalle")
    private String crDetalle;
    @Column(name = "codigo_alta")
    private String codigoAlta;
    @Column(name = "precio_unitario")
    private BigDecimal precioUnitario;
    @Column(name = "nombre_categoria")
    private String nombreCategoria;
    @Column(name = "nombre_subcategoria")
    private String nombreSubcategoria;
    @Column(name = "ano_vida_util")
    private Integer anoVidaUtil;
    @Column(name = "coeficiente")
    private BigDecimal coeficiente;
    @Column(name = "al_fecha_alta")
    private LocalDate alFechaAlta;
    @Column(name = "bja_codigo")
    private String bjaCodigo;
    @Column(name = "bja_doc_respaldo")
    private String bjaDocRespaldo;
    @Column(name = "bja_descripcion")
    private String bjaDescripcion;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "bja_motivo")
    private String bjaMotivo;
    @Column(name = "descripcion_motivo")
    private String descripcionMotivo;
    @Column(name = "depreciacion_acumulada")
    private BigDecimal depreciacionAcumulada;
    @Column(name = "fun_valor_neto")
    private BigDecimal valorNeto;
}
