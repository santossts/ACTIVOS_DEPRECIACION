package bo.gob.naabol.ifis.repository;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;


@Repository
public class DepreciacionRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Object[]> obtenerDepreciacion(String id, String id_sucursal, String id_subcategoria, String cod_activo, Date fecha) {
        Query query = entityManager.createNativeQuery(
            "SELECT * FROM fun_obtener_depreciacion(:id, :id_sucursal, :id_subcategoria, :cod_activo, :fecha)"
        );
        query.setParameter("id", id);
        query.setParameter("id_sucursal", id_sucursal);
        query.setParameter("id_subcategoria", id_subcategoria);
        query.setParameter("cod_activo", cod_activo);
        query.setParameter("fecha", fecha);
        return query.getResultList(); // Retorna List<Object[]>
    }
}
