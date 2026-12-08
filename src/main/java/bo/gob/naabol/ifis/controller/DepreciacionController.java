package bo.gob.naabol.ifis.controller;

import bo.gob.naabol.ifis.dto.DepreciacionDTO;
import bo.gob.naabol.ifis.dto.DepreciacionRequest;
import bo.gob.naabol.ifis.entity.CategoriaSubs;
import bo.gob.naabol.ifis.entity.InventarioOrdenado;
import bo.gob.naabol.ifis.entity.ResumenGrupoContable;
import bo.gob.naabol.ifis.entity.VmInventarioBajas;
import bo.gob.naabol.ifis.service.DepreciacionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/depreciacion")
public class DepreciacionController {

    private static final Logger logger = LoggerFactory.getLogger(DepreciacionController.class);

    @Autowired
    private DepreciacionService depreciacionService;

    @PostMapping("/")
    public ResponseEntity<List<DepreciacionDTO>> listar(@RequestBody DepreciacionRequest request) throws IOException {
        
        logger.info("Consultando depreciación con id: {}",  request.getId());
        
        List<DepreciacionDTO> data = depreciacionService.listar(
                request.getId(),
                request.getIdSucursal(),
                request.getIdSubcategoria(),
                request.getCodActivo(),
                request.getFecha()
        );
        return ResponseEntity.ok(data);
    }

    @GetMapping("/categoria")
    public ResponseEntity<?> listarCategorias() throws IOException {
        logger.info("lista de caracteristicas por tipo de bien");
        return ResponseEntity.ok(depreciacionService.listarCategoria());
    }

    @GetMapping("/categoria-subs/{idCategoria}")
    public ResponseEntity<List<CategoriaSubs>> obtenerPorIdCategoria(@PathVariable String idCategoria) throws IOException {
        logger.info("Obteniendo subcategorias por id de categoria: {}", idCategoria);
        List<CategoriaSubs> resultado = depreciacionService.obtenerPorIdCategoria(idCategoria);
        return resultado.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(resultado);
    }

    @GetMapping("/reporte-uno")
    public ResponseEntity<List<InventarioOrdenado>> getInventario(){
        logger.info("Reporte 1: INVENTARIO ORDENADO POR CODIGO DE ACTIVO");
        List<InventarioOrdenado> resultado = depreciacionService.obtenerTodo_reporte1();
        return resultado.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(resultado);
    }

    @GetMapping("/ordenado-por-categoria")
    public ResponseEntity<List<InventarioOrdenado>> getInventarioOrdenado() {
        logger.info("Reporte 2: INVENTARIO ORDENADO POR CATEGORIA - GRUPO CONTABLE");
        List<InventarioOrdenado> resultado = depreciacionService.obtenerOrdenadoPorCategoriaReporte2();
        return resultado.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(resultado);
    }

    @GetMapping("/ordenado-subcategoria")
    public ResponseEntity<List<InventarioOrdenado>> getInventarioOrdenadoPorSubcategoria() {
        List<InventarioOrdenado> resultado = depreciacionService.obtenerOrdenadoPorSubcategoriaReporte3();
        return resultado.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(resultado);
    }

    @GetMapping("/ordenado-oficina")
    public ResponseEntity<List<InventarioOrdenado>> getInventarioOrdenadoPorOficina() {
        List<InventarioOrdenado> resultado = depreciacionService.obtenerOrdenadoPorOficinaReporte4();
        return resultado.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(resultado);
    }

    @GetMapping("/ordenado-oficina-persona")
    public ResponseEntity<List<InventarioOrdenado>> getInventarioOrdenadoPorOficinaYPersona() {
        List<InventarioOrdenado> resultado = depreciacionService.obtenerOrdenadoPorOficinaYPersonaReporte5();
        return resultado.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(resultado);
    }

    @GetMapping("/resumen-grupo-contable")
    public List<ResumenGrupoContable> listar() {
        return depreciacionService.resumenGrupoContableReporte6();
    }

    @GetMapping("/lista-baja")
    public ResponseEntity<List<VmInventarioBajas>> getInventarioBajas() throws IOException{
        logger.info("Reporte 9: activos dados de baja");
        List<VmInventarioBajas> resultados = depreciacionService.obtenerActivosBaja();
        return resultados.isEmpty()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(resultados);
    }
}
