package bo.gob.naabol.ifis.repository;

import bo.gob.naabol.ifis.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoriaRepository extends JpaRepository<Categoria, UUID> {
}
