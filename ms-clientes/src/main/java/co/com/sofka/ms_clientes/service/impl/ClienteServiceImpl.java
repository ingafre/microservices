package co.com.sofka.ms_clientes.service.impl;

import co.com.sofka.ms_clientes.dto.ClienteDTO;
import co.com.sofka.ms_clientes.dto.ClienteEventDTO;
import co.com.sofka.ms_clientes.kafka.ClienteEventProducer;
import co.com.sofka.ms_clientes.model.Cliente;
import co.com.sofka.ms_clientes.repository.ClienteRepository;
import co.com.sofka.ms_clientes.service.ClienteService;
import lombok.AllArgsConstructor;
import org.apache.logging.log4j.util.Strings;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repository;
    private final ClienteEventProducer clienteEventProducer;

    @Override
    public Cliente crear(ClienteDTO dto) {
        if (dto == null || Strings.isEmpty(dto.identificacion()) || Strings.isEmpty(dto.nombre())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Datos incompletos del cliente");
        }

        Cliente cliente = repository.save(dtoToEntity(dto));

        enviarClienteEvent(cliente, "CREAR");

        return cliente;
    }

    @Override
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @Override
    public Cliente obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con id " + id));
    }

    @Override
    public Cliente actualizar(ClienteDTO dto, Long id) {
        Cliente clienteExistente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con id " + id));

        clienteExistente.setNombre(dto.nombre());
        clienteExistente.setGenero(dto.genero());
        clienteExistente.setEdad(dto.edad());
        clienteExistente.setIdentificacion(dto.identificacion());
        clienteExistente.setDireccion(dto.direccion());
        clienteExistente.setTelefono(dto.telefono());
        clienteExistente.setContrasena(dto.contrasena());
        clienteExistente.setEstado(dto.estado());

        Cliente clienteActualizado = repository.save(clienteExistente);

        enviarClienteEvent(clienteActualizado, "ACTUALIZAR");

        return clienteActualizado;
    }

    @Override
    public void eliminar(Long id) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado con id " + id));

        repository.delete(cliente);

        enviarClienteEvent(cliente, "ELIMINAR");
    }

    private Cliente dtoToEntity(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNombre(dto.nombre());
        cliente.setGenero(dto.genero());
        cliente.setEdad(dto.edad());
        cliente.setIdentificacion(dto.identificacion());
        cliente.setDireccion(dto.direccion());
        cliente.setTelefono(dto.telefono());
        cliente.setContrasena(dto.contrasena());
        cliente.setEstado(dto.estado());
        return cliente;
    }

    private void enviarClienteEvent(Cliente cliente, String accion) {
        clienteEventProducer.enviarClienteEvent(new ClienteEventDTO(cliente.getId(),
                cliente.getNombre(),
                cliente.getIdentificacion(),
                cliente.getDireccion(),
                cliente.getTelefono(),
                accion));
    }
}
