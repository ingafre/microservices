package co.com.sofka.ms_cuentas.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CuentaDTO(

        @NotBlank(message = "El número de cuenta es obligatorio")
        String numeroCuenta,

        @NotBlank(message = "El tipo de cuenta es obligatorio")
        String tipoCuenta,

        @DecimalMin(value = "0.0", inclusive = true, message = "El saldo inicial no puede ser negativo")
        BigDecimal saldoInicial,

        @NotNull(message = "El estado es obligatorio")
        Boolean estado,

        @NotNull(message = "El ID del cliente es obligatorio")
        Long clienteId

) {
}