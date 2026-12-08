package bo.gob.naabol.ifis.dto;

import lombok.Data;

@Data
public class DepreciacionRequest {

    private String id;
    private String idSucursal;
    private String idSubcategoria;
    private String codActivo;
    private String fecha; // 🔥 como String (más flexible)
}
