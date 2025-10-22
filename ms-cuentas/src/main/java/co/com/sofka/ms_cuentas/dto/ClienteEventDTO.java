package co.com.sofka.ms_cuentas.dto;

public record ClienteEventDTO(
        Long id,
        String nombre,
        String identificacion,
        String direccion,
        String telefono,
        String accion) {}
