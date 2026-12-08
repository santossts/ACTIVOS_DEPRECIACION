package bo.gob.naabol.ifis.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class CategoriaDTO {

    private UUID id;
    private String codigo;
    private String nombreCategoria;
    private Integer vidaUtil;
}
