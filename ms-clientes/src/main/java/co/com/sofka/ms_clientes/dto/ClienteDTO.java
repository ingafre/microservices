package co.com.sofka.ms_clientes.dto;

public record ClienteDTO(
        String nombre,
        String genero,
        Integer edad,
        String identificacion,
        String direccion,
        String telefono,
        String contrasena,
        Boolean estado) {
}
