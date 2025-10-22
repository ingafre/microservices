package co.com.sofka.ms_cuentas.dto;

import java.math.BigDecimal;

public record MovimientoDTO(
        String numeroCuenta, // from Cuenta
        String tipoMovimiento, // from Movimiento
        BigDecimal valorMovimiento // from Movimiento
) {}
