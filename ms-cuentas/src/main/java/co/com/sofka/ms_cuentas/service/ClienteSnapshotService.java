package co.com.sofka.ms_cuentas.service;

import co.com.sofka.ms_cuentas.dto.ClienteEventDTO;
import co.com.sofka.ms_cuentas.model.ClienteSnapshot;

import java.util.List;

public interface ClienteSnapshotService {

    ClienteSnapshot crear(ClienteEventDTO dto);

    ClienteSnapshot obtenerPorId(Long id);

    List<ClienteSnapshot> obtenerPorIds(List<Long> ids);

    ClienteSnapshot actualizar(ClienteEventDTO dto, Long id);

    void eliminar(Long id);

    void manejarCliente(ClienteEventDTO dto);
}
