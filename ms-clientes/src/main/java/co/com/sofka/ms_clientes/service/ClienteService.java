package co.com.sofka.ms_clientes.service;

import co.com.sofka.ms_clientes.dto.ClienteDTO;
import co.com.sofka.ms_clientes.model.Cliente;

import java.util.List;

public interface ClienteService {

    Cliente crear(ClienteDTO dto);

    List<Cliente> listar();

    Cliente obtenerPorId(Long id);

    Cliente actualizar(ClienteDTO dto, Long id);

    void eliminar(Long id);

}
