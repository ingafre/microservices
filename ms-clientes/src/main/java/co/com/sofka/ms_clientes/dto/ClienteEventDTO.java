package co.com.sofka.ms_clientes.dto;

public record ClienteEventDTO(
        Long id,
        String nombre,
        String identificacion,
        String direccion,
        String telefono,
        String accion) {
}
