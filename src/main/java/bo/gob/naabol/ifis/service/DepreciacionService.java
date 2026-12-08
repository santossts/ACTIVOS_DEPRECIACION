package bo.gob.naabol.ifis.service;

import bo.gob.naabol.ifis.dto.DepreciacionDTO;
import bo.gob.naabol.ifis.entity.*;

import java.util.Date;
import java.util.List;

public interface DepreciacionService {

    public List<DepreciacionDTO> listar(String id, String id_sucursal, String id_subcategoria, String cod_activo, String fecha);

    public List<Categoria> listarCategoria();

    public List<CategoriaSubs> obtenerPorIdCategoria(String idCategoria);

    public List<InventarioOrdenado> obtenerTodo_reporte1();

    public List<InventarioOrdenado> obtenerOrdenadoPorCategoriaReporte2();

    public List<InventarioOrdenado> obtenerOrdenadoPorSubcategoriaReporte3();

    public List<InventarioOrdenado> obtenerOrdenadoPorOficinaReporte4();

    public List<InventarioOrdenado> obtenerOrdenadoPorOficinaYPersonaReporte5();

    public List<ResumenGrupoContable> resumenGrupoContableReporte6();

    public List<VmInventarioBajas> obtenerActivosBaja();
}
