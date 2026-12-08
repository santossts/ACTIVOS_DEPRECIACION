package bo.gob.naabol.ifis.serviceImpl;

import bo.gob.naabol.ifis.dto.DepreciacionDTO;
import bo.gob.naabol.ifis.entity.*;
import bo.gob.naabol.ifis.repository.*;
import bo.gob.naabol.ifis.service.DepreciacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class DepreciacionImplService implements DepreciacionService {

    @Autowired
    private DepreciacionRepository depreciacionRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private CategoriaSubsRepository categoriaSubsRepository;

    @Autowired
    private InventarioOrdenadoRepository inventarioOrdenadoRepository;

    @Autowired
    private ResumenGrupoContableRepository resumenGrupoContableRepository;

    @Autowired
    private VmInventarioBajasRepository vmInventarioBajasRepository;

    @Override
    public List<DepreciacionDTO> listar(String id, String id_sucursal, String id_subcategoria, String cod_activo, String
        fecha) {

        Date fechaConvertida = java.sql.Date.valueOf(fecha); // formato YYYY-MM-DD

        List<Object[]> data = depreciacionRepository.obtenerDepreciacion( id, id_sucursal, id_subcategoria, cod_activo,fechaConvertida);
        List<DepreciacionDTO> lista = new ArrayList<>();

        for (Object[] row : data) {

            DepreciacionDTO dto = new DepreciacionDTO();

            dto.setId(String.valueOf(row[0]));
            dto.setCodigo((String) row[1]);
            dto.setNombreCategoria((String) row[2]);
            dto.setCodigoSub((String) row[3]);
            dto.setCodigoNumber(String.valueOf(row[4]));
            dto.setNombreSubcategoria((String) row[5]);
            dto.setCrCodigo((String) row[6]);
            dto.setCrDetalle((String) row[7]);
            dto.setCrGestion(((Number) row[8]).intValue());
            dto.setCrCodCarga((String) row[9]);
            dto.setCrEstado((String) row[10]);
            dto.setCrEstadoActivo((String) row[11]);
            dto.setPrecioUnitario(((Number) row[12]).doubleValue());
            dto.setObservaciones((String) row[13]);
            dto.setAlFechaAlta(String.valueOf(row[14]));
            dto.setAnos(((Number) row[15]).intValue());
            dto.setMeses(((Number) row[16]).intValue());
            dto.setDia(((Number) row[17]).intValue());
            dto.setAnoVidaUtil(((Number) row[18]).intValue());
            dto.setCoeficiente(((Number) row[19]).doubleValue());
            dto.setDepreciacionAcumulada(((Number) row[20]).doubleValue());
            dto.setValorNeto(((Number) row[21]).doubleValue());
            dto.setEstadoCalculado((String) row[22]);

            lista.add(dto);
        }

        return lista;
    }

    @Override
    public List<Categoria> listarCategoria() {
        return categoriaRepository.findAll();
    }

    @Override
    public List<CategoriaSubs> obtenerPorIdCategoria(String idCategoria) {
        return categoriaSubsRepository.findByIdCategoria(idCategoria);
    }

    @Override
    public List<InventarioOrdenado> obtenerTodo_reporte1() {
        return inventarioOrdenadoRepository.findAll();
    }

    @Override
    public List<InventarioOrdenado> obtenerOrdenadoPorCategoriaReporte2(){
        return inventarioOrdenadoRepository.findAllOrdenadoPorCategoria();
    }

    @Override
    public List<InventarioOrdenado> obtenerOrdenadoPorSubcategoriaReporte3(){
        return inventarioOrdenadoRepository.findAllOrdenadoPorSubcategoria();
    }

    @Override
    public List<InventarioOrdenado> obtenerOrdenadoPorOficinaReporte4(){
        return inventarioOrdenadoRepository.findAllOrdenadoPorOficina();
    }

    @Override
    public List<InventarioOrdenado> obtenerOrdenadoPorOficinaYPersonaReporte5(){
        return inventarioOrdenadoRepository.findAllOrdenadoPorOficinaYPersona();
    }

    @Override
    public List<ResumenGrupoContable> resumenGrupoContableReporte6() {
        return resumenGrupoContableRepository.findAll();
    }

    @Override
    public List<VmInventarioBajas> obtenerActivosBaja(){
        return vmInventarioBajasRepository.findAll();
    }
}
