package bo.gob.naabol.ifis.repository;

import bo.gob.naabol.ifis.entity.InventarioOrdenado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface InventarioOrdenadoRepository extends JpaRepository<InventarioOrdenado, UUID> {

    // O con consulta nativa si prefieres
    @Query(value = "SELECT * FROM vm_1_inventario_ordenado_codigo_activo ORDER BY nombre_categoria ASC", nativeQuery = true)
    List<InventarioOrdenado> findAllOrdenadoPorCategoria();

    @Query(value = "SELECT * FROM vm_1_inventario_ordenado_codigo_activo ORDER BY nombre_subcategoria ASC", nativeQuery = true)
    List<InventarioOrdenado> findAllOrdenadoPorSubcategoria();

    @Query(value = "SELECT * FROM vm_1_inventario_ordenado_codigo_activo ORDER BY of_nombre ASC", nativeQuery = true)
    List<InventarioOrdenado> findAllOrdenadoPorOficina();

    @Query(value = "SELECT * FROM vm_1_inventario_ordenado_codigo_activo ORDER BY of_nombre ASC, pe_nombre ASC", nativeQuery = true)
    List<InventarioOrdenado> findAllOrdenadoPorOficinaYPersona();
}
