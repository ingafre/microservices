package co.com.sofka.ms_cuentas.service.impl;

import co.com.sofka.ms_cuentas.dto.ClienteEventDTO;
import co.com.sofka.ms_cuentas.model.ClienteSnapshot;
import co.com.sofka.ms_cuentas.repository.ClienteSnapshotRepository;
import co.com.sofka.ms_cuentas.service.ClienteSnapshotService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ClienteSnapshotServiceImpl implements ClienteSnapshotService {

    private final ClienteSnapshotRepository repository;

    @Override
    public ClienteSnapshot crear(ClienteEventDTO dto) {
        return repository.save(dtoToEntity(dto));
    }

    @Override
    public ClienteSnapshot obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con id " + id));
    }

    public List<ClienteSnapshot> obtenerPorIds(List<Long> ids) {
        return repository.findByIdIn(ids);
    }

    @Override
    public ClienteSnapshot actualizar(ClienteEventDTO dto, Long id) {
        ClienteSnapshot clienteSnapshotExistente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con id " + id));

        clienteSnapshotExistente.setId(dto.id());
        clienteSnapshotExistente.setNombre(dto.nombre());
        clienteSnapshotExistente.setIdentificacion(dto.identificacion());
        clienteSnapshotExistente.setDireccion(dto.direccion());
        clienteSnapshotExistente.setTelefono(dto.telefono());
        clienteSnapshotExistente.setFechaCreacion(LocalDateTime.now());

        return repository.save(clienteSnapshotExistente);
    }

    @Override
    public void eliminar(Long id) {
        ClienteSnapshot clienteSnapshotExistente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con id " + id));


        repository.deleteById(id);
    }

    @Override
    public void manejarCliente(ClienteEventDTO dto) {
        if (dto != null && dto.accion() != null) {
            String accion = dto.accion();

            switch (accion) {
                case "CREAR":
                    crear(dto);
                    break;
                case "ACTUALIZAR":
                    actualizar(dto, dto.id());
                    break;
                case "DELETE":
                    eliminar(dto.id());
                    break;
            }
        }
    }

    private ClienteSnapshot dtoToEntity(ClienteEventDTO dto) {
        ClienteSnapshot clienteSnapshot = new ClienteSnapshot();
        clienteSnapshot.setId(dto.id());
        clienteSnapshot.setNombre(dto.nombre());
        clienteSnapshot.setIdentificacion(dto.identificacion());
        clienteSnapshot.setDireccion(dto.direccion());
        clienteSnapshot.setTelefono(dto.telefono());
        clienteSnapshot.setFechaCreacion(LocalDateTime.now());
        return clienteSnapshot;
    }


}
