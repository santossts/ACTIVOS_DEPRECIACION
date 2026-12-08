package bo.gob.naabol.ifis.repository;

import bo.gob.naabol.ifis.entity.VmInventarioBajas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VmInventarioBajasRepository extends JpaRepository<VmInventarioBajas, String> {

}
