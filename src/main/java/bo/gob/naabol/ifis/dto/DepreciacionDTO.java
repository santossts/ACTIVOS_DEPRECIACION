package bo.gob.naabol.ifis.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepreciacionDTO {
    
    private String id;
    private String codigo;
    private String nombreCategoria;
    private String codigoSub;
    private String codigoNumber;
    private String nombreSubcategoria;
    private String crCodigo;
    private String crDetalle;
    private Integer crGestion;
    private String crCodCarga;
    private String crEstado;
    private String crEstadoActivo;
    private Double precioUnitario;
    private String observaciones;
    private String alFechaAlta;
    private Integer anos;
    private Integer meses;
    private Integer dia;
    private Integer anoVidaUtil;
    private Double coeficiente;
    private Double depreciacionAcumulada;
    private Double valorNeto;
    private String estadoCalculado;

}
