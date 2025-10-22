package co.com.sofka.ms_cuentas.repository;

import co.com.sofka.ms_cuentas.model.ClienteSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteSnapshotRepository extends JpaRepository<ClienteSnapshot, Long> {

    List<ClienteSnapshot> findByIdIn(List<Long> ids);

}
